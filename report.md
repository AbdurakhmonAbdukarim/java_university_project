# Course Project Progress Report (`SE122_FP_V3`)

**Program:** ITPU Bachelor's Program Semester 3 (2026–2027)  
**Course:** Fundamentals of Programming (Java) II — Course Project (`SE122_FP_V3`)  
**Subject Area:** Furniture Warehouse  
**Developer:** Abdurakhmon Abdukarimov (`Abdurakhmon_Abdukarimov@student.itpu.uz`)  
**Architecture:** Pure Java Multilayer MVC (`Entity → DAL → Service → Controller → View → Startup`)  

---

## 1. Progress Report

| # | Stage | Start date | End date | Comment |
| --- | --- | --- | --- | --- |
| 1 | Task Clarification | 2026-09-28 | 2026-09-29 | Clarified Furniture Warehouse domain, constraints (Pure Java, no Spring), and 11-week plan; initialized `report.md`. |
| 2 | Analysis | 2026-09-30 | 2026-10-01 | Defined Basic (MVP), Additional, and Advanced functionality for Furniture Warehouse. |
| 3 | Use Cases | 2026-10-02 | 2026-10-03 | Defined user workflows: launch banner, list/sort all, search by parameters/ranges, help, error handling, exit. |
| 4 | Search for Solutions | 2026-10-04 | 2026-10-10 | Selected multilayer MVC + Front Controller (Command Pattern) + Factory + Reflection-based `PropertiesConfigImpl`. |
| 5 | Software Development | 2026-10-11 | 2026-12-26 | Completed Entity, DAL (semicolon CSV), Service, Front Controller + Command Pattern, View, Reflection Startup, and unit tests. |
| 6 | Development Completion | 2026-12-26 | 2026-12-26 | Verified all use cases, unit tests, repository cleanliness, and demonstration scenario. |
| 7 | Presentation | 2026-12-27 | 2026-12-27 | Scheduled 1-on-1 live demonstration. |

---

## 2. Analysis (Furniture Warehouse)

### Basic Functionality (MVP)
- Display application name (**Furniture Warehouse**), version, creation date, developer info, and command list on launch.
- Load furniture inventory (`Chair`, `Table`, `Sofa`) from semicolon-delimited CSV files (`chairs.csv`, `tables.csv`, `sofas.csv`).
- Browse all furniture items sorted by a selected order (e.g., price, name, quantity, total cost).
- Search furniture by category, exact attributes, or numeric ranges (e.g., `price=100;500`).
- Display clear messages when no matches are found or when invalid commands/parameters are entered.
- Exit cleanly via the `exit` command.

### Additional Functionality
- Reflection-based configuration (`PropertiesConfigImpl` reading `app.properties`) to wire layers without hardcoded switches.
- Command-line style query parser supporting quoted values (e.g., `name="Oak Dining Table"`) and range filters.
- Calculated `totalCost = price * quantity` on every furniture entity.

### Advanced Functionality (Future)
- Support for additional furniture categories (e.g., `Wardrobe`, `Desk`) by adding new entity/CSV source entries in `app.properties`.
- Pluggable non-CSV storage backend via the `Source<A>` abstraction.

---

## 3. Use Cases

1. **Launch Application**
   - **Action:** Run `Main` (optional properties file name in `args[0]`, default `app`).
   - **Result:** Displays **Furniture Warehouse** title, version, creation date, developer info, and available commands; waits for input (`> `).
2. **List All Furniture (Sorted)**
   - **Action:** Enter `list` or `list sort=price order=asc`.
   - **Result:** Outputs all inventory items with full details (ID, name, category, price, quantity, total cost, and category-specific properties) sorted as requested.
3. **Search Furniture**
   - **Action:** Enter `find chair material=Wood price=50;200`.
   - **Result:** Displays matching chairs within the price range, or a clear "No matching products found" message.
4. **Invalid Command / Error Handling**
   - **Action:** Enter an unknown command or malformed parameter.
   - **Result:** Prints a clear error message without crashing and waits for the next command.
5. **Exit Application**
   - **Action:** Enter `exit`.
   - **Result:** Displays goodbye message and terminates cleanly.

---

## 4. Development Completion & Reflection (Stage 6)

- **Use Case Verification:** All 5 documented use cases were tested and match the specification without discrepancies.
- **Functionality Progress:**
  - **Basic Functionality (MVP):** 100% implemented
  - **Additional Functionality:** 100% implemented (Reflection-based `PropertiesConfigImpl`, quoted query parser, range filters, `totalCost` calculation)
  - **Advanced Functionality:** 0% implemented (planned for future extensions: new categories via `app.properties` and non-CSV `Source` backends)
- **Unit Testing:** 100% passing (`EntityTest`, `CsvDaoTest`, `FurnitureServiceTest`, `ControllerTest`, `PropertiesConfigTest`).

### Demonstration Scenario (Stage 7)
1. Launch `com.epam.bsp.startup.Main` to display the **Furniture Warehouse** banner, version, creation date, developer info, and command list.
2. Run `list sort=price order=desc` to show all 12 items sorted by price.
3. Run `find chair material=Mesh price=100;200` and `find sofa foldable=true` to demonstrate multi-parameter and range filtering.
4. Run `cost` to display the total inventory value across all categories.
5. Enter an invalid command (e.g., `find unknown`) to demonstrate graceful error handling, then run `exit` to terminate cleanly.

### Advantages, Disadvantages & Future Improvements
- **Advantages:** Strict layer isolation (`View → Controller → Service → DAL → Entity`), Front Controller + Command Pattern, Reflection-based `PropertiesConfigImpl` eliminating hardcoded switches, zero external runtime dependencies.
- **Disadvantages:** Read-only CSV persistence without interactive create/update commands in this console version.
- **Improvements:** Add interactive write/update CSV operations and additional furniture categories (`Wardrobe`, `Desk`) via `app.properties`.
