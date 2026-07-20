<div align="center">

# OpenRPG Addon Template

**Template for creating [openRPG](https://github.com/lucmadev/openRPG) addons**

</div>

## Requirements

- Java 25+
- Paper server 26.2+
- [openRPG](https://github.com/lucmadev/openRPG) plugin in `plugins/`

## How to use this template

### 1. Clone

```bash
git clone <your-repo>
cd OpenRPG-template
```

Rename the project to your liking:

| File | Change |
|---|---|
| `settings.gradle.kts` | `rootProject.name = "MyAddon"` |
| `src/main/resources/plugin.yml` | `name: MyAddon` |
| `src/main/kotlin/org/lucma/openRPGTemplate/` | Move the code to your own package |

### 2. Add the openRPG API

Copy the openRPG JAR into the `libs/` folder:

```bash
cp /path/to/openRPG.jar libs/
```

> `build.gradle.kts` is already configured with `flatDir` to compile against any JAR placed in `libs/`.

### 3. Build

```bash
./gradlew build
```

The compiled JAR will be at `build/libs/`.

### 4. Test

Place the JAR in your Paper server's `plugins/` folder (alongside `openRPG.jar`) and start the server.

## openRPG API

Check the [API documentation](docs/API_EN.md) to learn how to:

- Obtain the API via `ServicesManager`
- Register custom classes, conditions, effects, and stat modifiers
- Read and modify player data (level, EXP, talents)
- Use the Party system

### Quick example

```kotlin
val api = Bukkit.getServicesManager().load(OpenRPGAPI::class.java)

// Register a class
api.registerClass(MyClass())

// Register a skill programmatically
api.registerSkill(
    id = "my_skill",
    name = "My Skill",
    description = "Custom effect",
    className = "my_class",
    condition = api.createCondition("always", emptyMap())!!,
    effect = api.createEffect("damage_bonus", mapOf("bonus" to 0.15))!!
)
```

## Example addons

Check out these real projects for inspiration:

- [**Improved Skills**](https://github.com/lucmadev/openRPG-improved-skills) — Addon that adds extra conditions and effects to openRPG
- [**Procedural Dungeons**](https://github.com/lucmadev/openRPG-procedural-dungeons) — Procedural dungeons using openRPG's Party system

## Project structure

```
OpenRPG-template/
├── build.gradle.kts          # Gradle build configuration
├── settings.gradle.kts       # Project name
├── gradle.properties         # Version and group
├── libs/                     # Place openRPG.jar here
│   └── README.txt
├── docs/
│   ├── API_ES.md             # API docs (ES)
│   ├── API_EN.md             # API docs (EN)
│   ├── SKILLS_YAML_ES.md     # Skills via YAML (ES)
│   └── SKILLS_YAML_EN.md     # Skills via YAML (EN)
└── src/main/
    ├── kotlin/.../OpenRPGTemplate.kt   # Entry point
    ├── java/.../OpenRPGTemplateLoader.java  # Plugin loader
    └── resources/plugin.yml            # Plugin descriptor
```
