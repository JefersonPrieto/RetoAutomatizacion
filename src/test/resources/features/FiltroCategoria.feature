# language: es
Característica:Como usuario quiero filtrar productos por categoría en
               la tienda Toolshop para encontrar rápidamente las herramientas que necesito


  Escenario:  Filtrar por una categoría y validar que los productos pertenecen a ella

    Dado      que el cliente se encuentra en la página principal de Toolshop
    Cuando    filtra por la categoria Hammer
    Entonces  todos los productos mostrados pertenecen a la categoría "Hammer"
