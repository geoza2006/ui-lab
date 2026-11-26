# UI Lab

Selected parts: Part 1 - Selenium IDE and Part 4 - Cypress.

The selenium-ide folder contains the Selenium IDE project and Java export. Run from that folder:

    $env:Path = (Split-Path $env:CHROMEDRIVER) + ";" + $env:Path
    npx --yes selenium-side-runner@4.0.13 ui-lab.side

The cypress folder contains end-to-end specs, configuration, custom commands, screenshots and videos. Run:

    cd cypress
    npm install
    npx cypress run --browser chrome

The tests create a unique Lab Pizza on every run and never use Clear Ratings.
