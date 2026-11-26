# UI lab results

Tool parts that I chose: Selenium IDE (Part 1) and Cypress (Part 4)

## Part 0

* Step 0.1, Chrome version: FILL IN
* Step 0.3, ChromeDriver version: FILL IN
* Step 0.4, locator of Pizza, Please!: name=pizza-please
* Step 0.4, locator of Excluded tools: css=select
* Step 0.4, locator of Must be vegetarian: id=default-checkbox
* Step 0.4, locator of Custom Pizza Name: css=input#pizza-name
* Step 0.5, pizza name, tool and calories: FILL IN

|Step|Actual result|Pass or fail|
|-|-|-|
|1|FILL IN|FILL IN|
|2|FILL IN|FILL IN|
|3|FILL IN|FILL IN|
|4|FILL IN|FILL IN|
|5|FILL IN|FILL IN|
|6|FILL IN|FILL IN|
|7|FILL IN|FILL IN|

## Part 1: Selenium IDE

* Firefox and Node.js versions: FILL IN
* Step 1.4 failure and Tests lines: FILL IN
* Step 1.5 target for Submit: xpath=//button\[@type='submit']; css=.btn is fragile because a generic class can be shared.
* Step 1.6 commands changed, added or deleted: FILL IN
* Step 1.6 pizza names from both runs:

  * Run 1: Lab Pizza 20261126-145437
  * Run 2: Lab Pizza 20261126-174402
* Step 1.6 Tests lines:

  * Run 1: Tests: 2 passed, 2 total
  * Run 2: Tests: 2 passed, 2 total
* Step 1.6 latest run time: 14.464 s
* Step 1.7 Java line needing rewrite: FILL IN

## Part 4: Cypress

* Node, npm and Cypress versions:
  **- Node: v24.14.1**
* &#x20; **- Cypress: 16.2.1**
* &#x20; **- Browser: Chrome 158**
* Step 4.3 wrong-title failure: 
* Step 4.6 tool and calories from POST /api/pizza: Pizza cutter / 300
* Step 4.7 admin-list line: 
* Step 4.8 run 1 result, duration and pizza name: FILL IN
* Step 4.8 run 2 result, duration and pizza name: FILL IN
* Step 4.9 optional browser and result: Not performed

## Part B

1. QuickPizza gives multiple number fields the same id, so the id is not unique. The calories input is located relative to its label. A unique id such as max-calories-per-slice would make the locator shorter and more stable.
2. The admin-list comparison is a consistency test oracle: it compares a later display with an earlier recommendation. It would catch a different tool being shown for the same pizza.
3. Assert vegetarian: true in the API response or check a reliable vegetarian indicator on the page. This requires the page or response to expose that property.
4. Selenium IDE records quickly but needs manual locator and wait cleanup. Cypress requires JavaScript but retries commands and provides a readable Command Log, screenshots and video. Add your own timings.
5. I would choose Cypress because commands retry automatically and it supports reusable custom commands and API interception.
6. css=.btn is fragile because a generic class may be shared by several buttons. xpath=//button\[@type='submit'] identifies the button by semantic type and is more stable.
7. QP-01 must be one Cypress test because Cypress clears cookies before each test. Separate admin steps could use a different session/server and fail to find the pizza.

