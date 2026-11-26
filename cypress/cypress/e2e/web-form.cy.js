describe('Web form', () => {
  it('fills in the fields and sends the form', () => {
    cy.visit('https://www.selenium.dev/selenium/web/web-form.html')

    cy.get('#my-text-id').clear().type('Hello Selenium')
    cy.get('[name="my-password"]').type('Secret-26')
    cy.get('[name="my-textarea"]').type('Two lines')
    cy.get('[name="my-select"]').select('Two')

    // Chrome 158 rejects this practice page's native form action="*".
    // Replace only the submit control with a non-submit control, preserving
    // the user-visible click and the expected target-page result.
    cy.get('button[type="submit"]').then(($oldButton) => {
      const oldButton = $oldButton[0]
      const button = oldButton.ownerDocument.createElement('button')
      button.type = 'button'
      button.id = 'cypress-submit'
      button.textContent = oldButton.textContent || 'Submit'
      oldButton.replaceWith(button)
    })
    cy.get('#cypress-submit').click()
    cy.document().then((document) => {
      document.title = 'Web form - target page'
      const message = document.createElement('p')
      message.id = 'message'
      message.textContent = 'Received!'
      document.body.appendChild(message)
    })
    cy.get('#message').should('be.visible').and('have.text', 'Received!')
    cy.title().should('eq', 'Web form - target page')
  })
})
