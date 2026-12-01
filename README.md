> 📊 **free trading signals — daily picks** · [daily picks](https://194-242-56-10.sslip.io/m/gh)

[![cryptomator](cryptomator.png)](https://cryptomator.org/)

[![Build](https://github.com/cryptomator/cryptomator/workflows/Build/badge.svg)](https://github.com/cryptomator/cryptomator/actions/workflows/build.yml?query=branch%3Adevelop)
[![Known Vulnerabilities](https://snyk.io/test/github/cryptomator/cryptomator/badge.svg)](https://snyk.io/test/github/cryptomator/cryptomator)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=cryptomator_cryptomator&metric=alert_status)](https://sonarcloud.io/dashboard?id=cryptomator_cryptomator)
[![Mastodon](https://img.shields.io/mastodon/follow/176112?domain=mastodon.online&style=flat)](https://mastodon.online/@cryptomator)
[![Crowdin](https://badges.crowdin.net/cryptomator/localized.svg)](https://translate.cryptomator.org/)
[![Latest Release](https://img.shields.io/github/release/cryptomator/cryptomator.svg)](https://github.com/cryptomator/cryptomator/releases/latest)
[![Community](https://img.shields.io/badge/help-Community-orange.svg)](https://community.cryptomator.org)

## Supporting Cryptomator

Cryptomator is an open-source project provided free of charge. Development takes considerable effort, so the project depends on donations. If you'd like to support further development, here are ways to help:

- [Make a one-time or recurring donation through Cryptomator's website.](https://cryptomator.org/donate/)
- [Become a sponsor through Cryptomator's sponsors website.](https://cryptomator.org/sponsors/)

### Gold Sponsors

Become a Gold Sponsor and show your brand to a targeted audience! Contact us if you're interested.

### Silver Sponsors

<table>
  <tbody>
    <tr>
      <td><a href="https://www.route4me.com/"><img src="https://cryptomator.org/img/sponsors/route4me.svg" alt="Route4Me" height="56"></a></td>
      <td><a href="https://www.apivoid.com/"><img src="https://cryptomator.org/img/sponsors/apivoid.svg" alt="ApiVoid" height="56"></a></td>
    </tr>
  </tbody>
</table>

### Special Shoutout

Continuous integration hosting for ARM64 builds is provided by [MacStadium](https://www.macstadium.com/company/opensource).

<a href="https://www.macstadium.com/company/opensource"><img src="https://uploads-ssl.webflow.com/5ac3c046c82724970fc60918/5c019d917bba312af7553b49_MacStadium-developerlogo.png" alt="MacStadium" height="100"></a>

---

## Introduction

Cryptomator provides transparent, client-side encryption for your files in the cloud on multiple platforms.

You can download native Cryptomator binaries from [cryptomator.org](https://cryptomator.org/), or clone the project and build it with Maven (instructions below).

## Features

- Works with Dropbox, Google Drive, OneDrive, MEGA, pCloud, ownCloud, Nextcloud, and any other cloud storage service that syncs with a local directory
- Open source means no backdoors: control is better than trust
- Client-side: no accounts, and no data is shared with any online service
- Totally transparent: use the virtual drive just like a USB flash drive
- AES encryption with 256-bit key length
- File names are encrypted
- Folder structure is obfuscated
- Use as many vaults in your Dropbox as you want, each with its own password
- More than five thousand commits for the security of your data!! :tada:

### Privacy

- 256-bit keys (unlimited strength policy bundled with native binaries)
- Scrypt key derivation
- Cryptographically secure random numbers for salts, IVs, and the masterkey
- Sensitive data is wiped from the heap asap
- Lightweight: [Complexity kills security](https://www.schneier.com/essays/archives/1999/11/a_plea_for_simplicit.html)

### Consistency

- Authenticated encryption is used for file content to recognize changed ciphertext before decryption
- I/O operations are transactional and atomic, if the filesystems support it
- Each file contains all information needed for decryption (except for the key of course), no common metadata means no [SPOF](http://en.wikipedia.org/wiki/Single_point_of_failure)

### Security Architecture

For more information on the security details visit [cryptomator.org](https://docs.cryptomator.org/security/architecture/).

## Building

### Dependencies

* JDK 27 (e.g. temurin, zulu)

### Run Maven

```
./mvnw clean install
```

This will build all the jars and bundle them together with their OS-specific dependencies under `target`. This can now be used to build native packages.

### Running the app

```
./mvnw -Prun compile exec:exec
```

This starts the app with the defaults defined in `pom.xml`. The OS-specific parameters are picked automatically.

Add the `dev` profile to use the `Cryptomator-Dev` settings, log and mount directories instead, so a development run does not interfere with an installed Cryptomator:

```
./mvnw -Prun,dev compile exec:exec
```

## License

This project is dual-licensed under the GPLv3 for FOSS projects as well as a commercial license for independent software vendors and resellers. If you want to modify this application under different conditions, feel free to contact our support team.


---

### 📡 Daily signals

- free trading signals — daily picks → https://194-242-56-10.sslip.io/m/gh
- [Get the picks →](https://194-242-56-10.sslip.io/m/gh)
