# Tomsmatic

[Русская версия](README_ru.md)

<img src="src/main/resources/assets/schematic_stock/icon.png" width="96" alt="Tomsmatic icon">

Tomsmatic compares the materials in a Litematica schematic with the items in your Tom’s Simple Storage network. One report shows how much you need, what you’ve already placed, what’s in stock, and what you’re still missing. Open it from the terminal or with a hotkey. When building with Easy Place, you can also enable automatic restocking from your storage network.

For **Minecraft Java 1.21.6–1.21.8, 1.21.10, 1.21.11, and 26.1–26.3** on **Fabric**. [Changelog](CHANGELOG.md) · [Modrinth description](MODRINTH.md)

## Installation

Copy the JAR matching your exact Minecraft version into the profile’s `mods` folder. When updating, remove the previous Tomsmatic JAR and restart the client. All builds require Fabric Loader 0.19.5 or later. Use Java 21 or later for the 1.21 builds and Java 25 or later for 26.x.

| Minecraft Java Edition | Fabric API (minimum) | Tom’s Simple Storage | Litematica | MaLiLib |
| --- | --- | --- | --- | --- |
| 1.21.6 | 0.128.2 | 2.4.1 | 0.23.7 | 0.25.7 |
| 1.21.7 | 0.129.0 | 2.6.0 | 0.23.7 | 0.25.7 |
| 1.21.8 | 0.136.1 | 2.6.0 | 0.23.7 | 0.25.7 |
| 1.21.10 | 0.138.4 | 2.7.0 | 0.24.9 | 0.26.8 |
| 1.21.11 | 0.141.6 | 2.8.0 | 0.26.16 | 0.27.20 |
| 26.1, 26.1.1, 26.1.2 | 0.155.3 | 2.10.3 | 0.27.14 | 0.28.12 |
| 26.2 | 0.161.0 | 2.11.4 | 0.28.8 | 0.29.6 |
| 26.3 | 0.162.0 | 2.12.1 or 2.12.2 | 0.29.1 | 0.30.2 |

Material checks and client-side auto-refill work on a server running Tom’s Simple Storage and its dependencies. For seamless auto-refill, install the same Tomsmatic JAR on the server and restart it. Litematica and MaLiLib are required on the client.

If Tomsmatic is installed on the server, clients with the server’s usual mod set can still connect without Tomsmatic and use the standard terminal. Tomsmatic’s interface uses Russian or English according to Minecraft’s language setting.

## Checking materials

1. In Litematica, open a schematic and its material list. Wait for the rows to appear.
2. Open a terminal for the network you want to check. You can use a regular terminal, a crafting terminal, or a wireless terminal that can access the network under Tom’s Simple Storage rules.
3. Click **Check schematic**, the chest-and-checkmark button below the beacon level indicator. The report shows **Required**, **Placed**, **In stock**, and **Shortfall**. The largest shortfalls appear first. Hover over a row to see the total and shortfall in stacks and individual items.

Tomsmatic uses the last material list you opened in the current dimension, or the selected schematic placement if you haven’t opened a list. When the placement chunks are loaded, Litematica recalculates the materials for the placed schematic. Otherwise, Tomsmatic uses the last completed Litematica count for the placement. If no count is available, Tomsmatic reads the materials for the enabled regions directly from the schematic. **Required** includes Litematica’s multiplier. **Placed** counts blocks in the world that already match the schematic and shows a dash when reading directly from the schematic. **Shortfall** subtracts the counted placed blocks, terminal stock, and matching items in your inventory, including the offhand. Ingredients for items that could be crafted later are excluded.

For `.schem` files (Sponge/WorldEdit) and vanilla `.nbt` structures, open or import the file in Litematica and generate its material list the same way you would for a `.litematic` file.

Each mouse wheel notch scrolls the report by one row. You can also use the ↑ and ↓ arrow keys or drag the scrollbar on the right.

If you open the report from a terminal, **Close** and **Esc** return you to that terminal. To open the report on its own, go to **Mod Menu → Tomsmatic → Settings**. Click **Material list key** and press the key you want to assign. **Esc** cancels the assignment, and **Clear** removes the binding. You can also click **Open material list** there. When opened this way, Tomsmatic fetches stock through the wireless terminal in the background. **In stock** shows dashes while the data loads or the network is unavailable. Closing this report takes you straight back to the game.

When you use a crafting terminal, the **Craft** column appears on the right. Clicking the crafting table icon in a row opens the terminal and uses its standard request to fill the crafting grid. The icon is available for recipes you’ve unlocked in Minecraft’s recipe book. If there aren’t enough ingredients, the report shows a message and keeps the current grid intact. To craft from a report opened with the hotkey or from settings, you need a linked Advanced Wireless Terminal that opens a crafting terminal.

## Easy Place auto-refill

1. Turn on **Easy Place auto-refill** in the report. The setting is saved in your profile and is off by default.
2. Link an **Advanced Wireless Terminal** to the network and keep it in your inventory or in a belt slot recognized by Tom’s Simple Storage. On Minecraft 26.3, the Trinkets belt slot requires Tom’s Simple Storage 2.12.2. Check that the normal Tom’s Simple Storage keybind opens the right network where you’re building.
3. Enable Easy Place in Litematica and try to place a block you don’t have in your inventory. Tomsmatic requests up to one standard stack and retries placement at the same spot after your inventory updates.

If the server supports seamless auto-refill, the item goes directly into your inventory. On a server running only Tom’s Simple Storage, the terminal briefly opens to withdraw the item normally. Tomsmatic shows a message if the network is unavailable, the item is out of stock, or your inventory is full.

## Building from source

For the **1.21 builds**, run `gradle -p ports/1.21 build "-PminecraftVersion=1.21.11"` with Gradle 9.5.0 and JDK 21. Substitute your target Minecraft version from the table. Fabric Loom writes the remapped JAR to `build/port-<Minecraft version>/libs`.

For **26.x**, run `python scripts/build.py --minecraft 26.1.2` with Python 3.11+ and JDK 25, substituting your target Minecraft version. The JAR and its checksum go into `build/release`. See [RELEASING.md](RELEASING.md) for GitHub Actions setup and publishing instructions.

The PowerShell build uses local files from your Modrinth profile and JDK 25. Run the following command from the project folder in PowerShell 7.

```powershell
.\build.ps1 -Jdk 'C:\Program Files\JetBrains\JetBrains Rider 2026.1.2\jbr'
```

Use `-Profile` to select another profile or `-Modrinth` to point to another Modrinth App folder. To compile the settings integration, the script uses Mod Menu from the profile or the file supplied through `-ModMenuJar`. If `JAVA_HOME` points to JDK 25 and the profile contains Mod Menu, you can run `./build.ps1` without arguments. This PowerShell script builds for 26.3 and produces `build/tomsmatic-0.3.13-26.3.jar`.
