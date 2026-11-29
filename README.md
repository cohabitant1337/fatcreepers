# 🍔 Fat Creepers

A lightweight, comedic Minecraft mod for **Fabric** and **NeoForge** (`26.2` – `26.3`) that adds chunky, waddling **Fat Creepers** and hearty **Burgers**!

> **Download:** Available on [Modrinth](https://modrinth.com/mod/fat-creepers)

---

## ✨ Features

* **Fat Creeper (`fatcreepers:fat_creeper`)**
  * Custom chunky geometry with a breathing belly, splayed legs, and side-to-side waddling animations.
  * **30 HP** (1.5x vanilla health), **0.75x movement speed**, and **1.5x explosion radius**.
  * Spawns naturally in the world with a **5% chance** in place of regular Creepers.
  * Drops **1–2 Burgers** and Gunpowder when defeated.
  * Scatters burger crumb particles upon exploding.
* **Burger (`fatcreepers:burger`)**
  * Restores **8 hunger points** (4 drumsticks) and high saturation.
  * Applies **Slowness I** for 10 seconds after eating.
  * **Interactive Feeding:** Right-clicking a regular vanilla Creeper with a Burger transforms it into a Fat Creeper!

---

## 🔧 Installation

1. Install **Fabric Loader** (with [Fabric API](https://modrinth.com/mod/fabric-api)) for Minecraft `26.3`.
2. Download the matching `fatcreepers-*.jar` file from the [Releases](https://github.com/cohabitant1337/fat-creepers) page (or Modrinth).
3. Place the `.jar` file into your `.minecraft/mods` folder.

---

## 🛠️ Building from Source

This project uses **Stonecutter** for multi-version and multi-loader development:

```bash
./gradlew ":26.3-fabric:build"
```

Compiled `.jar` files can be found in `versions/<version>/build/libs/`.

---

## 📄 License

This project is licensed under the **MIT License**.
