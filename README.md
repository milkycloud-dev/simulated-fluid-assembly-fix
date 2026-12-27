> **Source-Available Engineering Portfolio (All Rights Reserved — View Only)**
>
> Author: **Sergi Marchenko** (`admin@milkydev.xyz`, `milkydev.xyz`, `milkycloud-dev`) | Rights Holder: **Inflexus.world / Sergi Marchenko**
>
> Public visibility on GitHub is strictly for technical portfolio review and public prior-art attribution and **is NOT a license**. Copying, compiling for deployment, running on third-party servers, commercial exploitation, redistribution, decompilation, or AI/LLM adaptation is strictly prohibited without prior written permission. See [`LICENSE-PROPRIETARY.md`](LICENSE-PROPRIETARY.md), [`NOTICE-PATCHES.md`](NOTICE-PATCHES.md), and the canonical legal registry & DMCA policy at **[https://inflexus.world/abuse](https://inflexus.world/abuse)** (`inflexus.mc@gmail.com`).
>
> *Historical releases:* Any permissions explicitly granted under prior open-licensed (MIT) releases remain bounded strictly to those historical releases and existing license notices are preserved intact.

<p align="center"><img src="assets/icon.png" width="128" height="128" alt="Simulated Fluid Assembly Fix icon"></p>

<h1 align="center">Simulated Fluid Assembly Fix</h1>

<p align="center">NeoForge 1.21.1 mod that stops the Create Simulated Physics Assembler from turning water, lava and other fluid blocks into physics objects.</p>

<p align="center">
  <a href="https://github.com/milkycloud-dev/simulated-fluid-assembly-fix/actions/workflows/build.yml"><img src="https://github.com/milkycloud-dev/simulated-fluid-assembly-fix/actions/workflows/build.yml/badge.svg" alt="Build"></a>
  <a href="https://github.com/milkycloud-dev/simulated-fluid-assembly-fix/releases/latest"><img src="https://img.shields.io/github/v/release/milkycloud-dev/simulated-fluid-assembly-fix" alt="Release"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-proprietary-lightgrey" alt="License: proprietary"></a>
</p>

<p align="center"><a href="#english">English</a> | <a href="#русский">Русский</a></p>

<a id="english"></a>

## English

### Overview

The Physics Assembler from Create Simulated collects a group of connected blocks and turns it into a moving physics body. It also collects water and lava next to the structure. A fluid block inside a physics body behaves badly: it keeps flowing, updates its neighbours every tick and, on the server this mod was written for, crashed the game.

The mod keeps fluids out of assembly in two ways:

- **Mixin.** `SimAssemblyContraption.movementAllowed` is asked about every block the assembler wants to take. The mod answers `false` for any block whose fluid state is not empty.
- **Block tags.** `minecraft:water`, `minecraft:lava` and `minecraft:bubble_column` are added to `create:non_movable` and `simulated:non_movable`, so the assembler and regular Create contraptions skip them even if the mixin target changes.

The mixin targets the class by name and uses `require = 0`. The mod compiles without Create Simulated, and a future version that renames the method only loses the mixin part, the game still starts.

### Requirements

- Minecraft 1.21.1
- NeoForge 21.1 or newer, or a NeoForge-based hybrid core
- Create Simulated (`simulated`) 1.0 or newer
- Java 21

### Installation

Download `simulated-fluid-assembly-fix-<version>.jar` from [Releases](https://github.com/milkycloud-dev/simulated-fluid-assembly-fix/releases) and put it into `mods/` on the server. The block tags are data, so clients do not need the jar. On start the log shows `SimFluidAssemblyFix v1.0.0 loaded`.

There is no configuration.

### Releases

Every tag `v*` is built by GitHub Actions from this source and published in [Releases](../../releases). The build log of each release is public, so every jar can be traced to its commit.

### Source history

The original source of 1.0.0 was lost. The code here is reconstructed from the release jar and compared with it method by method, including string constants. The logic is unchanged; one log line lost a dash, and the jar now has a mod icon.

### Known limitations

- The check refuses every block that holds a fluid, waterlogged blocks included. A waterlogged slab or stair is left behind when the structure is assembled.
- Modded fluids are refused by the mixin, but only the three vanilla blocks are in the tags.
- With `require = 0` a silent miss is possible: if Create Simulated renames `movementAllowed`, only the tags remain in effect and nothing is logged.

### License

Proprietary, all rights reserved. Official release binaries may be run unmodified on servers you operate. Copying, modifying or redistributing the code or the binaries requires written permission. Full terms: [LICENSE](LICENSE).

<a id="русский"></a>

## Русский

### Обзор

Physics Assembler из Create Simulated собирает группу соединённых блоков и превращает её в движущееся физическое тело. Заодно он забирает воду и лаву рядом с постройкой. Жидкий блок внутри физического тела ведёт себя плохо: продолжает течь, каждый тик обновляет соседей, а на сервере, для которого писался мод, ронял игру.

Мод не пускает жидкости в сборку двумя способами:

- **Миксин.** У `SimAssemblyContraption.movementAllowed` спрашивают про каждый блок, который хочет забрать сборщик. Мод отвечает `false` для любого блока с непустым состоянием жидкости.
- **Теги блоков.** `minecraft:water`, `minecraft:lava` и `minecraft:bubble_column` добавлены в `create:non_movable` и `simulated:non_movable`, так что сборщик и обычные механизмы Create пропускают их, даже если цель миксина изменится.

Миксин находит класс по имени и стоит с `require = 0`. Мод собирается без Create Simulated, а версия, в которой метод переименуют, потеряет только миксин, игра всё равно запустится.

### Требования

- Minecraft 1.21.1
- NeoForge 21.1 и новее или гибридное ядро на NeoForge
- Create Simulated (`simulated`) 1.0 и новее
- Java 21

### Установка

Скачать `simulated-fluid-assembly-fix-<версия>.jar` из [Releases](https://github.com/milkycloud-dev/simulated-fluid-assembly-fix/releases) и положить в `mods/` на сервере. Теги блоков это данные, поэтому клиентам jar не нужен. При запуске в логе появится `SimFluidAssemblyFix v1.0.0 loaded`.

Настроек нет.

### Релизы

Каждый тег `v*` собирается из этих исходников в GitHub Actions и публикуется в [Releases](../../releases). Лог сборки каждого релиза открыт, так что любой jar можно сверить с его коммитом.

### История исходников

Исходники версии 1.0.0 были утеряны. Код здесь восстановлен по jar релиза и сверен с ним по каждому методу, включая строковые константы. Логика не изменилась; из одной строки лога убрано тире, и у jar появилась иконка мода.

### Известные ограничения

- Проверка отказывает любому блоку с жидкостью, включая заводнённые. Заводнённая плита или ступенька остаются на месте при сборке.
- Модовые жидкости отсекает миксин, а в тегах только три ванильных блока.
- Из-за `require = 0` возможен тихий промах: если Create Simulated переименует `movementAllowed`, останутся работать только теги, и в лог ничего не попадёт.

### Лицензия

Проприетарная, все права защищены. Официальные сборки из релизов можно запускать без изменений на своих серверах. Копировать, изменять и распространять код или сборки можно только с письменного разрешения. Полный текст: [LICENSE](LICENSE).
