Feature: Flujo bancario completo en Parabank


  Scenario: Registro, Abrir cuenta y Transferencia
    Given Raquel se registra y queda logueada
    When abre una nueva cuenta
    And transfiere dinero entre dos cuentas
    And cierra sesion
    And ingresa nuevamente al sistema
    Then ingreso al sistema
