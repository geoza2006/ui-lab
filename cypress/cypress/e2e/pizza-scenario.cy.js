// Goal: verify that a restricted custom pizza reaches the admin list.
describe('QP-01 A custom pizza reaches the admin list', () => {
  it('follows QP-01 steps 1 to 7', () => {
    const d = new Date()
    const two = n => String(n).padStart(2, '0')
    const stamp = d.getFullYear() + two(d.getMonth() + 1) + two(d.getDate()) + '-' + two(d.getHours()) + two(d.getMinutes()) + two(d.getSeconds())
    const pizzaName = 'Lab Pizza ' + stamp

    // Step 1
    cy.visit('https://quickpizza.grafana.com')
    cy.get('h1').should('have.text', 'Looking to break out of your pizza routine?')
    // Step 2
    cy.contains('label', 'Advanced').click()
    cy.contains('label', 'Max Calories per Slice').should('be.visible')
    cy.get('select').should('be.visible')
    cy.get('#default-checkbox').should('be.visible')
    cy.get('input#pizza-name').should('be.visible')
    // Step 3
    cy.contains('label', 'Max Calories per Slice').parent().find('input').clear().type('600')
    cy.get('select').select('Knife')
    cy.get('#default-checkbox').check({ force: true })
    cy.get('input#pizza-name').clear().type(pizzaName)
    cy.contains('label', 'Max Calories per Slice').parent().find('input').should('have.value', '600')
    cy.get('select').should(($select) => {
      const selected = $select.val()
      expect(selected).to.include('Knife')
    })
    cy.get('#default-checkbox').should('be.checked')
    cy.get('input#pizza-name').should('have.value', pizzaName)
    // Step 4
    cy.intercept('POST', '/api/pizza').as('pizza')
    cy.get('button[name="pizza-please"]').click()
    cy.wait('@pizza').its('response.statusCode').should('eq', 200)
    cy.get('@pizza').then(({ request, response }) => {
      expect(request.body.maxCaloriesPerSlice).to.equal(600)
      const { pizza, calories } = response.body
      cy.contains('#recommendations p', 'Name:').should('have.text', 'Name: ' + pizza.name)
      cy.contains('#recommendations p', 'Tool:').should('have.text', 'Tool: ' + pizza.tool)
      cy.contains('#recommendations p', 'Calories per slice:').should('have.text', 'Calories per slice: ' + calories)
      expect(pizza.name).to.equal(pizzaName)
      expect(pizza.tool).not.to.equal('Knife')
      expect(calories).to.be.at.most(600)
      cy.wrap(pizza.tool).as('tool')
    })
    cy.screenshot('qp01-step4-recommendation')
    // Step 5
    cy.get('button[name="rate-5"]').click()
    cy.get('#rate-result').should('have.text', 'Please log in first.')
    cy.screenshot('qp01-step5-login-needed')
    // Step 6
    cy.adminLogin('admin', 'admin')
    cy.contains('Latest pizza recommendations').should('be.visible')
    // Step 7
    cy.get('@tool').then(tool => {
      cy.contains('li', pizzaName).should('contain', '(tool=' + tool + ',')
    })
    cy.screenshot('qp01-step7-admin-list')
  })
})
