# language: es
Característica: Registro de usuario nuevo
                Como usuario de ToolShop,
                Quiero registrarme en la página
                Para iniciar sesion con mi usuario recien creado

    Escenario: Registrar usuario nuevo

        Dado que ingreso al formulario de registro de usuario
        Y completo los datos del formulario y creo el nuevo usuario
          | nombre   | apellido | fechaNacimiento | pais     | codigoPostal | numero  | calle        | ciudad | estado         | telefono   | clave            |
          | Jeferson | Prieto   | 2001-04-16      | Colombia | 5514         | 1234567 | CALLE#54B 14 | BOGOTA | Cundinamarca   | 3214217731 | Credibanco2026** |
        Cuando inicio sesión con el nuevo usuario recién creado
        Entonces ingreso exitosamente al perfil
