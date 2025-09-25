<!--
  Copyright (c) 2025 Bradley Larrick. All rights reserved.

  Licensed under the Apache License v2.0
  http://www.apache.org/licenses/LICENSE-2.0

  Unless required by applicable law or agreed to in writing, software
  distributed under the License is distributed on an "AS IS" BASIS,
  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  See the License for the specific language governing permissions and
  limitations under the License.
 -->

# Spotbugs Report Error Demonstration

This is a project that demonstrates how the `spotbug-maven-plugin`, starting with version
`4.9.5.0`, fails to generate the spotbugs report and include it in the site whenever
the `site-deploy` goal is specified.

**Note:** This problem seems to be tied to the `site-deploy` goal; when the site is generated
locally, the report appears.

## Environment

- Windows 10
- Java 17
- Maven 3.9.11

## To Demonstrate the Error

The POM specifies version `4.9.4.0` of the `spotbug-maven-plugin`. The site URL
defined in `DistributionManagement` is the directory `target/deploy`.

1. Run a build with the 'good' version of the plugin:

```
mvn clean verify site-deploy
```

The listing for `target/deploy` is:

```
09/20/2025  08:40 AM    <DIR>          .
09/20/2025  08:40 AM    <DIR>          ..
09/20/2025  08:40 AM    <DIR>          apidocs
09/20/2025  08:40 AM    <DIR>          css
09/20/2025  08:40 AM             4,421 dependency-info.html
09/20/2025  08:40 AM             3,480 distribution-management.html
09/20/2025  08:40 AM    <DIR>          fonts
09/20/2025  08:40 AM    <DIR>          images
09/20/2025  08:40 AM    <DIR>          img
09/20/2025  08:40 AM             3,579 index.html
09/20/2025  08:40 AM    <DIR>          js
09/20/2025  08:40 AM             5,185 plugin-management.html
09/20/2025  08:40 AM             5,734 plugins.html
09/20/2025  08:40 AM             4,635 project-info.html
09/20/2025  08:40 AM             3,556 project-reports.html
09/20/2025  08:40 AM             3,605 spotbugs.html
09/20/2025  08:40 AM               350 spotbugs.xml
09/20/2025  08:40 AM             4,357 summary.html
              10 File(s)         38,902 bytes
```
And the Spotbugs report shows up in the Project Reports section of the site.

2. Run a build again with the new plugin version:

```
mvn -Dspotbugs.plugin.version=4.9.5.0 clean verify site-deploy
```

The listing for `target/deploy` is now:

```
09/20/2025  08:52 AM    <DIR>          .
09/20/2025  08:52 AM    <DIR>          ..
09/20/2025  08:52 AM    <DIR>          apidocs
09/20/2025  08:52 AM    <DIR>          css
09/20/2025  08:52 AM             4,421 dependency-info.html
09/20/2025  08:52 AM             3,480 distribution-management.html
09/20/2025  08:52 AM    <DIR>          fonts
09/20/2025  08:52 AM    <DIR>          images
09/20/2025  08:52 AM    <DIR>          img
09/20/2025  08:52 AM             3,579 index.html
09/20/2025  08:52 AM    <DIR>          js
09/20/2025  08:52 AM             5,185 plugin-management.html
09/20/2025  08:52 AM             5,734 plugins.html
09/20/2025  08:52 AM             4,635 project-info.html
09/20/2025  08:52 AM             3,367 project-reports.html
09/20/2025  08:52 AM               350 spotbugs.xml
09/20/2025  08:52 AM             4,357 summary.html
               9 File(s)         35,108 bytes
```

And the Spotbugs report is not included in the Project Reports section of the site.
