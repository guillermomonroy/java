#include <stdio.h>
#include <string.h>
#include <assert.h>

// Funciones de la calculadora
float sumar(float a, float b) {
    return a + b;
}

float restar(float a, float b) {
    return a - b;
}

float multiplicar(float a, float b) {
    return a * b;
}

float dividir(float a, float b) {
    if (b == 0) {
        printf("Error: División por cero.\n");
        return 0;
    }
    return a / b;
}

// Pruebas unitarias
void pruebas_unitarias() {
    assert(sumar(2, 3) == 5);
    assert(restar(5, 3) == 2);
    assert(multiplicar(4, 2) == 8);
    assert(dividir(10, 2) == 5);
    assert(dividir(10, 0) == 0); // División por cero debe retornar 0

    printf("✅ Todas las pruebas unitarias pasaron correctamente.\n\n");
}

// Menú de la calculadora
void menu_calculadora() {
    int opcion;
    float num1, num2, resultado;

    do {
        printf("===== Calculadora en C =====\n");
        printf("1. Sumar\n");
        printf("2. Restar\n");
        printf("3. Multiplicar\n");
        printf("4. Dividir\n");
        printf("0. Salir\n");
        printf("Selecciona una opción: ");
        scanf("%d", &opcion);

        if (opcion == 0) break;

        printf("Ingresa el primer número: ");
        scanf("%f", &num1);
        printf("Ingresa el segundo número: ");
        scanf("%f", &num2);

        switch (opcion) {
            case 1:
                resultado = sumar(num1, num2);
                printf("Resultado: %.2f\n\n", resultado);
                break;
            case 2:
                resultado = restar(num1, num2);
                printf("Resultado: %.2f\n\n", resultado);
                break;
            case 3:
                resultado = multiplicar(num1, num2);
                printf("Resultado: %.2f\n\n", resultado);
                break;
            case 4:
                resultado = dividir(num1, num2);
                printf("Resultado: %.2f\n\n", resultado);
                break;
            default:
                printf("Opción no válida.\n\n");
        }

    } while (opcion != 0);
}

// Función para verificar credenciales
int iniciar_sesion() {
    char usuario[20];
    char contrasena[20];

    printf("===== Inicio de Sesión =====\n");
    printf("Usuario: ");
    scanf("%s", usuario);
    printf("Contraseña: ");
    scanf("%s", contrasena);

    if (strcmp(usuario, "jamin") == 0 && strcmp(contrasena, "12345") == 0) {
        printf("\nBienvenido, Jamin. Acceso concedido.\n");
        return 1;
    } else if (strcmp(usuario, "guillermo") == 0 && strcmp(contrasena, "12345678910") == 0) {
        printf("\n🎉 Felicidades Guillermo, has ingresado de manera correcta.\n");
        return 1;
    } else {
        printf("\n❌ Usuario o contraseña incorrectos. Acceso denegado.\n");
        return 0;
    }
}

// Función principal
int main() {
    if (iniciar_sesion()) {
        pruebas_unitarias();  // Ejecutamos pruebas
        menu_calculadora();   // Mostramos la calculadora
    }

    return 0;
}
