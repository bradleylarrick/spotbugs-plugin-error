/*
 * Copyright (c) 2021-2025 Bradley Larrick. All rights reserved.
 *
 * Licensed under the Apache License v2.0
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.natuna;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/**
 * Provides basic encoding and decoding for hexadecimal strings.
 *
 * @since 2.2.1
 */
public class Base16 {

  /** Hexadecimal alphabet, uppercase. */
  private static final byte[] UPPERCASE = "0123456789ABCDEF".getBytes(StandardCharsets.UTF_8);

  /** Hexadecimal alphabet, lowercase. */
  private static final byte[] LOWERCASE = "0123456789abcdef".getBytes(StandardCharsets.UTF_8);

  /** Mask for the lower 4 bits. */
  private static final short MASK_4BITS = 0x0F;

  /** Mask for the lower 8 bits. */
  private static final short MASK_8BITS = 0xFF;

  /** Constructs a hexadecimal encoder/decoder. */
  public Base16() {
    // Intentionally left blank.
  }

  /**
   * Converts an array of bytes into an array of characters representing the hexadecimal values of
   * each byte in order. Defaults to uppercase hexadecimal digits.
   *
   * @param data a {@code byte[]} to convert
   * @return a {@code byte[]} containing hexadecimal characters
   */
  public byte[] encode(final byte[] data) {
    return encode(data, false);
  }

  /**
   * Converts an array of bytes into an array of characters representing the hexadecimal values of
   * each byte in order.
   *
   * @param data a {@code byte[]} to convert
   * @param toLowercase {@code true} converts to lowercase, {@code false} to uppercase
   * @return a {@code byte[]} containing hexadecimal characters
   */
  public byte[] encode(final byte[] data, final boolean toLowercase) {
    return encode(data, toLowercase ? LOWERCASE : UPPERCASE);
  }

  /**
   * Converts an array of bytes into an array of characters representing the hexadecimal values of
   * each byte in order.
   *
   * @param data a {@code byte[]} to convert
   * @param alphabet the hexadecimal alphabet to use
   * @return a {@code byte[]} containing hexadecimal characters
   */
  byte[] encode(final byte[] data, final byte[] alphabet) {
    return encode(data, 0, data.length, alphabet);
  }

  /**
   * Converts an array of {@code len} bytes, starting at {@code offset}, into an array of characters
   * representing the hexadecimal values of each byte in order.
   *
   * @param data a {@code byte[]} to convert
   * @param offset the starting point within the array
   * @param len the number of bytes to encode
   * @param toLowercase {@code true} converts to lowercase, {@code false} to uppercase
   * @return a {@code byte[]} containing hexadecimal characters
   */
  public byte[] encode(
      final byte[] data, final int offset, final int len, final boolean toLowercase) {
    return encode(data, offset, len, toLowercase ? LOWERCASE : UPPERCASE);
  }

  /**
   * Converts the given {@link ByteBuffer} to an array of bytes representing the hexadecimal values
   * of the source buffer. By definition the returned array will be exactly double the length of the
   * given buffer.
   *
   * <p>The conversion is performed using uppercase characters.
   *
   * @param buffer the {@code ByteBuffer} to convert
   * @return the converted array
   * @since 3.0.1
   */
  public byte[] encode(final ByteBuffer buffer) {
    return encode(buffer, false);
  }

  /**
   * Converts the given {@link ByteBuffer} to an array of bytes representing the hexadecimal values
   * of the source buffer. By definition the returned array will be exactly double the length of the
   * given buffer.
   *
   * <p>The conversion is performed using lowercase characters when {@code toLowercase} is {@code
   * true}; otherwise uppercase characters are used.
   *
   * @param buffer the {@code ByteBuffer} to convert
   * @param toLowercase returns lowercase characters when {@code true}
   * @return the converted array
   * @since 3.0.1
   */
  public byte[] encode(final ByteBuffer buffer, final boolean toLowercase) {
    return encode(getByteArray(buffer), toLowercase);
  }

  /**
   * Converts an array of {@code len} bytes, starting at {@code offset}, into an array of characters
   * representing the hexadecimal values of each byte in order.
   *
   * @param data a {@code byte[]} to convert
   * @param offset the starting point within the array
   * @param length the number of bytes to encode
   * @param alphabet the hexadecimal alphabet to use
   * @return a {@code byte[]} containing hexadecimal characters
   */
  byte[] encode(final byte[] data, final int offset, final int length, final byte[] alphabet) {
    final byte[] buffer = new byte[2 * length];

    var inLen = length;
    var inNdx = offset;
    for (int ndx = 0; inLen > 0; ndx += 2, inLen--) {
      final byte hexValue = data[inNdx++];
      buffer[ndx] = alphabet[(hexValue >>> 4) & MASK_4BITS];
      buffer[ndx + 1] = alphabet[hexValue & MASK_4BITS];
    }

    return buffer;
  }

  /**
   * Converts a {@code String} of hexadecimal digits into an array of bytes of those same values. An
   * exception is thrown if the passed String contains an odd number of characters or a
   * non-hexadecimal digit.
   *
   * @param value a {@code String} containing hexadecimal digits
   * @return a {@code byte[]} of the decoded hexadecimal value
   */
  public byte[] decode(final String value) {
    return decode(value.getBytes(StandardCharsets.UTF_8));
  }

  /**
   * Converts an array of character bytes representing hexadecimal values into an array of bytes of
   * those same values. The returned array will be half the length of the passed array, as it takes
   * two characters to represent any given byte. An exception is thrown if the passed char array has
   * an odd number of elements or contains a non-hexadecimal digit.
   *
   * @param data An array of character bytes containing hexadecimal digits
   * @return a {@code byte[]} of the decoded hexadecimal value
   */
  public byte[] decode(final byte[] data) {
    return decode(data, 0, data.length);
  }

  /**
   * Converts the given {@link ByteBuffer} of character bytes representing hexadecimal values into
   * an array of bytes of those values. By definition the returned array will be exactly half the
   * length of the given buffer. The method throws an exception if the given buffer contains an odd
   * number of values.
   *
   * @param buffer the {@code ByteBuffer} of characters bytes to convert
   * @return the converted value
   * @since 3.0.1
   */
  public byte[] decode(final ByteBuffer buffer) {
    return decode(getByteArray(buffer));
  }

  /**
   * Converts an array of character bytes representing hexadecimal values, starting and {@code
   * offset} and continuing for {@code len} bytes, into an array of bytes of those same values. The
   * returned array will be half the given {@code len}, as it takes two characters to represent any
   * given byte. An exception is thrown if {@code len} is an odd number or@{code data} contains a
   * non-hexadecimal digit.
   *
   * @param data An array of character bytes containing hexadecimal digits
   * @param offset the position within the array to start decoding
   * @param len the number of bytes to decode
   * @return a {@code byte[]} of the decoded hexadecimal value
   */
  public byte[] decode(final byte[] data, final int offset, final int len) {
    if (len % 2 != 0) {
      throw new IllegalArgumentException("Odd number of characters");
    }

    final byte[] result = new byte[len / 2];

    var inLen = len;
    var inOffset = offset;
    for (int i = 0; inLen > 0; i++, inLen -= 2) {
      var newVal = toDigit(data[inOffset], inOffset) << 4;
      inOffset++;
      newVal += toDigit(data[inOffset], inOffset);
      inOffset++;
      result[i] = (byte) (newVal & MASK_8BITS);
    }

    return result;
  }

  /**
   * Returns a byte array reflecting the contents of the given {@link ByteBuffer}.
   *
   * @param buffer the {@code ByteBuffer} to read
   * @return the contents as a {@code byte[]}
   * @since 3.0.1
   */
  private byte[] getByteArray(final ByteBuffer buffer) {
    return Arrays.copyOf(buffer.array(), buffer.remaining());
  }

  /**
   * Converts the given hexadecimal character to in integer. An exception is thrown if the given
   * character is an invalid hexadecimal digit.
   *
   * @param ch the character to convert
   * @param index the position of the character in its source
   * @return the integer value of the character
   */
  private int toDigit(final byte ch, final int index) {
    final var digit = Character.digit(ch, 16);
    if (digit < 0) {
      throw new IllegalArgumentException(
          "Invalid hexadecimal character '" + (char) ch + "' at position " + index);
    }

    return digit;
  }
  
  public boolean equals(Object that) {
	  return super.equals(that);
  }
}
