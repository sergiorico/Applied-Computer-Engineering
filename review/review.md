# Repository Review — Group 8

**Course:** Applied Datateknik, Mid Sweden University  
**Group:** 8  
**Project name:** Age of War (2D Strategy Game)  
**Repository:** https://github.com/HallinJr/Applied-Computer-Engineering  
**Review date:** 2026-03-04  
**Reviewer:** GitHub Copilot (automated evidence-based review) Claude Sonnet 4.6  

---

## 1. Repository Summary

### Project purpose
A 2D side-scrolling strategy game (Age of War) implemented in Java using Swing. Two opposing sides (player and enemy) advance units across a shared battlefield. The design models multiple historical eras (Stone Age, Medieval, Future), each with four unit types and a base structure.

### Technology stack
Java (Swing/AWT for rendering), IntelliJ IDEA project format (`AgeOfWar.iml`). No build automation tool (no Maven or Gradle). Images (PNG) are bundled under `src/images/`.

### Current development state
Early but structured. The visual rendering loop, unit movement, and stop-on-collision logic are functional. All entity classes (3 eras × 4 unit types = 12 units, plus 3 base types) are implemented as shells. However, combat, resource generation, base upgrading, GUI controls for spawning, and win/loss conditions are not yet implemented. Only the Stone Age era is wired into the entry point; `StageController` is completely empty.

---

## 2. Evidence-Based Checklist of Good Practices

Scale: **Yes / Partly / No / Unclear**

### 2.1 Structure and organization

**The repository has a clear and logical folder structure.**  
Assessment: Yes  
Evidence: `src/` is divided into `controller/`, `entity/` (with `base/`, `Stage/`, `unit/`) and `view/`. Images are in `src/images/`.  
Comment: The package layout follows a recognizable MVC-like separation. The `entity/unit/` sub-packages per era are a good scaling decision.

**Source code, tests, configuration, and documentation are separated appropriately.**  
Assessment: No  
Evidence: There are no test files and no documentation files anywhere in the repository. `AgeOfWar.iml` is the only project-configuration file.  
Comment: A `tests/` folder and a README are both completely absent. Adding them is the most important structural improvement at this stage.

**File and folder names are meaningful and consistent.**  
Assessment: Partly  
Evidence: Class names such as `Swordsman`, `StoneAgeBase`, `MovementController`, and `GameController` are clear. However, the `Stage/` folder uses a capital letter inconsistently with lowercase `base/`, `unit/`, and `controller/`; `SuperDude` is a placeholder name rather than a descriptive entity name.  
Comment: Fix the `Stage` folder casing to match the rest. Replace `SuperDude` with a meaningful unit name once the design is settled.

**The repository avoids unnecessary generated files or clutter.**  
Assessment: Partly  
Evidence: The `.idea/` IntelliJ settings folder is committed (four IDE files visible), though the `.gitignore` correctly excludes `out/`. No compiled `.class` files are present.  
Comment: The `.idea/` folder typically contains machine-generated IDE state that is not useful to other contributors. Consider adding `.idea/` to `.gitignore` (except possibly `misc.xml` and `modules.xml`).

### 2.2 Code quality

**The code appears correct and runnable.**  
Assessment: Partly  
Evidence: The application entry point (`Main.java`) compiles and wires together the rendering panel, game loop (16 ms Swing `Timer`), and unit movement. Units render with flipped sprites for the enemy side. However, running requires manually setting up the classpath in IntelliJ — there is no build script.  
Comment: The core rendering loop is functional. Several core gameplay subsystems (combat, resource accumulation, UI buttons) are still missing, so the game is not yet playable in a meaningful sense.

**The code follows consistent style and coding conventions.**  
Assessment: Partly  
Evidence: Most classes use consistent indentation and naming. However, access modifiers are inconsistently applied: several fields in `Swordsman`, `StoneAgeBase`, and `StoneAge` are package-private (no modifier) rather than `private`. The `StageController` class is completely empty.  
Comment: Apply `private` to fields consistently and remove or delete empty skeleton classes until they are implemented.

**The code is readable and reasonably modular.**  
Assessment: Yes  
Evidence: Core behaviour is separated into `MovementController` (movement and stop-on-collision), `GameController` (wires movement), `Map` (rendering), and `entity` classes. The `BaseUnit` and `BaseBase` interfaces cleanly define the contracts.  
Comment: Good use of interfaces as contracts. As more logic is added (combat, resource tracking), consider adding dedicated `CombatController` and `ResourceController` classes to keep `GameController` manageable.

**There are no major obvious code smells (duplication, overly large files, unclear naming).**  
Assessment: Partly  
Evidence: The 12 unit implementation classes (4 per era × 3 eras) are structurally identical: only field values (health, damage, image path, cost) differ. This is significant repetition across `stoneAge/`, `medieval/`, and `future/` packages.  
Comment: Consider an abstract base class (e.g., `AbstractUnit`) that holds common fields and implementations, leaving subclasses to supply only the values that vary. This would reduce duplication substantially.

### 2.3 Documentation

**The repository contains a clear README.**  
Assessment: No  
Evidence: There is no `README.md` or any other documentation file anywhere in the repository.  
Comment: A README is the first thing any reviewer or collaborator will look for. Add one as a priority.

**The README explains how to install, run, and use the system.**  
Assessment: No  
Evidence: No README exists.  
Comment: At minimum, document which JDK version is required, how to open/run the project in IntelliJ, and what the Escape key does (the only documented user interaction found in `Main.java`).

**The documentation would help a new developer understand and contribute to the project.**  
Assessment: No  
Evidence: No README, no Javadoc, no inline comments explaining design decisions.  
Comment: Brief Javadoc on interfaces (`BaseUnit`, `BaseBase`, `BaseStage`) and a top-level architecture note in the README would go a long way.

**Important design decisions or setup details are documented.**  
Assessment: No  
Evidence: The interface-based entity design and the three-era progression model are meaningful choices, but they are not documented anywhere.  
Comment: A short `dev/` or `docs/` note explaining the stage/unit/base model would help the second group member and future reviewers.

### 2.4 Testing

**The repository contains tests.**  
Assessment: No  
Evidence: No `test/` folder, no JUnit dependency, no test files anywhere.  
Comment: Testing a Swing game is admittedly non-trivial, but unit logic (damage, health, cost, collision detection) can be tested in isolation without rendering. Add at least a few JUnit tests for `MovementController` and entity health logic.

**Tests are relevant to the main functionality.**  
Assessment: No  
Evidence: No tests exist.  
Comment: Good candidates for first tests: `MovementController.move()` stops a unit when blocked, `BaseUnit.isAlive()` returns false after health <= 0, `StoneAge.getStageUnits()` returns exactly 4 units.

**Tests can be executed with clear instructions.**  
Assessment: No  
Evidence: No tests and no build tool.  
Comment: Once tests are added, a build tool (Maven or Gradle) would allow `mvn test` or `./gradlew test` — much clearer than IDE-only execution.

**Tests appear to pass, or there is evidence that they have been run successfully.**  
Assessment: No  
Evidence: No tests exist.

### 2.5 Collaboration and development practices

**Commit history suggests incremental development.**  
Assessment: Partly  
Evidence: 4 commits total: `init`, `entity and images for units`, `All base classes are created`, `colision detection`. The progression shows logical steps.  
Comment: The four commits do reflect a reasonable build-up, but the cadence is very low. More frequent, smaller commits would make the history more useful as a development log.

**Commit messages are meaningful.**  
Assessment: Partly  
Evidence: Messages such as "All base classes are created" and "colision detection" describe what changed. There is a minor typo ("colision" should be "collision").  
Comment: Decent for the size of the project; just fix the typo and continue with this descriptive style.

**There is evidence of collaboration between both students.**  
Assessment: No  
Evidence: All 4 commits are from a single author (`alha2310 <alha2310@student.miun.se>`). No other contributor appears in `git log`.  
Comment: This is a significant concern. The second group member should begin committing their own work. Consider using branches or pull requests to make individual contributions visible.

---

## 3. What Is Being Done Well

1. **Interface-based entity design.** `BaseUnit`, `BaseBase`, and `BaseStage` are cleanly defined as Java interfaces, making it easy to swap or extend implementations without changing rendering or controller code.
2. **Complete asset library.** All 15 PNG images (5 per era) are present and referenced correctly, showing that visual design has been planned ahead across all three eras.
3. **Working rendering loop.** The Swing `Timer` at 16 ms, unit positioning, sprite flipping for the enemy side, and ground rendering in `Map.java` all work together to produce a running visual prototype.
4. **Collision detection implemented.** `MovementController` correctly stops units from overlapping using a nearest-unit lookahead, which is the foundation needed before combat can be added.
5. **Sensible package hierarchy.** The separation of `controller`, `entity`, and `view` packages, and the further sub-division of `entity` by type and era, scales well for the amount of content planned.

---

## 4. What Needs Improvement

1. **No README or documentation.** There is no explanation of what the project is, how to run it, or how it is structured. This is the single most impactful easy improvement.
2. **Only one contributor visible in git history.** All 4 commits come from one student. The second team member's contributions are not visible in the repository.
3. **No tests.** No JUnit tests or test directory exist. Unit logic (health, damage, cost, collision) is fully testable without a display.
4. **Core gameplay logic not implemented.** Combat resolution, resource generation, GUI spawning buttons, base upgrading, and win/loss conditions are all absent. `StageController` is an empty class. Most of the requirements (FR-1, FR-3, FR-4, FR-5, FR-7) are not yet started.
5. **Significant code duplication across unit classes.** The 12 unit classes (4 per era) repeat the same field declarations and method bodies; only constant values differ. Introduce an abstract base class to eliminate the repetition.

---

## 5. Evaluation Against Requirements

### 5.1 Functional Requirements

| Requirement | Description | Status | Evidence | Comment |
|---|---|---|---|---|
| FR-1 | Generate resources over time. | Not implemented | No resource counter, timer, or coin-tracking logic found in any class. `getPassiveCoinDrop()` exists on `BaseBase` but is never called. | The interface method exists — wire it into the game loop with a counter variable. |
| FR-2 | Allow the player to spawn units using resources. | Not implemented | No UI buttons, no spawn trigger, and no resource check anywhere. `StoneAge.getStageUnits()` creates a fixed set at startup, not on demand. | The entity classes (unit types, costs) are ready; the missing piece is a spawn UI and resource deduction. |
| FR-3 | Implement combat between players. | Not implemented | `MovementController` stops units on collision but does not apply damage. `getDamage()` and `setHealth()` are defined on `BaseUnit` but never called during gameplay. | Extend `MovementController` (or add a `CombatController`) to deal damage each frame when two opposing units are in contact. |
| FR-4 | Allow base progression. | Not implemented | Three era classes (`StoneAge`, `Medieval`, `Future`) exist along with corresponding base classes. `StageController` is empty. Only `StoneAge` is used in `Main.java`. | Implement `StageController` to handle the upgrade trigger and switch between era instances. |
| FR-5 | Track base health and determine win and lose conditions. | Not implemented | `BaseBase.getHealth()` and `isAlive()` are defined, but there is no game-loop check for base health reaching zero. | Add a check after each movement/combat tick; display a win/lose screen or trigger FR-7. |
| FR-6 | Provide a GUI showing base, units, health, and resources. | Partly | `Map.java` renders bases and units with correct images. Health bars and a resource counter are not rendered. | The rendering foundation is solid. Add `g.drawString()` or progress bars for health and resources in `paintComponent`. |
| FR-7 | Restart the game after winning or losing. | Not implemented | No game-over screen, no restart button, and no reset logic exists. Escape key exits the JVM entirely. | Once FR-5 detects a winner, show an overlay with a restart option that re-initialises stages and resets the timer. |

### 5.2 Non-Functional Requirements

| Requirement | Description | Status | Evidence | Comment |
|---|---|---|---|---|
| NFR-1 | Run without noticeable lag. | Unclear | The 16 ms Swing `Timer` targets ~60 FPS and iterates over a small unit list. Performance has not been benchmarked and the full gameplay loop is not implemented. | Likely fine at current scale; revisit after combat and resource ticks are added to the same update loop. |
| NFR-2 | Be intuitive for new users. | Not implemented | There are no on-screen instructions, no labels, and no control UI. The only user interaction is Escape to quit, buried in `Main.java`. | Add axis labels, unit cost displays, and a brief instruction panel before the game begins. |
| NFR-3 | Handle errors gracefully. | Not implemented | No exception handling is present. Image loading uses `Toolkit.getDefaultToolkit().getImage(getClass().getResource(...))`, which returns silently if the path is missing (images are skipped rather than crashing). | The silent skip prevents crashes, but null images produce invisible units with no feedback. Add a fallback or log a warning. |

---

## 6. Overall Assessment

### Summary judgment
The project has a well-thought-out entity model and a working visual prototype for unit movement and rendering. The interface-based design shows good object-oriented thinking. However, the vast majority of the functional requirements — including combat, resources, base progression, and win/loss — are not yet implemented. Documentation is entirely absent, there are no tests, and only one student is visibly contributing. The project needs significant work on both gameplay logic and engineering practices before it can be considered complete.

### Confidence in this review
High for structure, code quality, and what is/isn't implemented. The review is based on direct inspection of all source files, image assets, commit history, and the `.gitignore` and project file.

### Limitations of this review
The application was not executed; rendering correctness is assessed from code reading only. It is possible the second student is contributing through pair programming without separate commits, which cannot be verified from the repository alone.

---

## 7. Suggested Improvements

1. **Add a README.** Document the project goal, JDK version, how to open and run in IntelliJ, and what the current controls are. This takes less than an hour and immediately raises the review quality.
2. **Add a build tool (Maven or Gradle).** Remove the IntelliJ-specific `AgeOfWar.iml` dependency so the project can be built and tested from the command line. This also enables CI if needed.
3. **Implement combat in `MovementController`.** When two opposing units are within `attackRange` of each other, call `setHealth(-damage)` on the opponent each tick. This unlocks FR-3 and is the core gameplay feature needed next.
4. **Introduce an abstract unit class.** Create `AbstractUnit` implementing `BaseUnit` with `health`, `x`, `y`, `isEnemy`, `getDamage`, `setHealth`, `isAlive`, `getX/Y/Width/Height` etc. as concrete methods. The 12 concrete classes then need only override `getUnitCost`, `getDamage`, `getName`, `getImage`, and starting health.
5. **Make the second student's contributions visible.** Ensure the second group member commits their own code under their own identity. Use branches and pull requests to track who did what.
