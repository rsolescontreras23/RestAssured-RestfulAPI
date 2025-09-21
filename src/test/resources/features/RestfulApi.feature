@ObjectsTestAll
Feature: API de tecnología

  Como usuario de la tienda de tecnología
  Quiero obtener la lista de todos los objetos
  Para poder ver la información de cada uno de estos.

  @CP01-Objects
  Scenario: Obtener todas los objetos exitosamente
    Given el actor establece el endpoint de la tienda
    When el actor realiza una solicitud GET
    Then el codigo de respuesta debe ser 200

  @CP02-Objects @Post-Object
   Scenario Outline: Crear un objeto exitosamente
    Given el actor establece el endpoint de la tienda
    When el actor crea un objeto con el "<name>" "<year>" "<price>" "<cpu>" "<hardisk>"
    Then el codigo de respuesta debe ser 200

   Examples:
     |name            |year|price |cpu          | hardisk|
     |Objeto de prueba|2025|399.99|Intel Core i9| 1 TB  |


  @CP03-Objects @Put-Object
  Scenario Outline: Modificar un objeto exitosamente
    Given el actor establece el endpoint de la tienda
    And el actor crea un objeto con el "Objeto de prueba" "2025" "399.99" "Intel Core i9" "1 TB"
    When el actor actualiza un objeto con los datos "<name>" "<year>" "<price>" "<cpu>" "<hardisk>"
    Then el codigo de respuesta debe ser 200

    Examples:
      | name             | year | price  | cpu           | hardisk   |
      | Objeto modificado | 2026 | 899.99 | Intel Core i11 | 2 TB      |