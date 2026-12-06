# Ejercicio 1: Sistema de cuentas bancarias

### 1.- Si se elimina SaldoInsuficienteException de la interfaz OperacionesBancarias pero se mantiene en CuentaAhorros, ¿el código compila? ¿Por qué?
- No compila, ya que un método que implementa una interfaz no puede declarar una excepción checked que no esté permitida por el método de la interfaz. Por lo tanto, SaldoInsuficienteException debe estar especificada en el método retirar() de OperacionesBancarias.

### 2.- ¿Por qué depositar un monto negativo no requiere usar try-catch y retirar sí?
- Porque MontoInvalidoException es una excepción que hereda de RuntimeException, lo que la convierte en una excepción unchecked y el compilador no obliga a manejarla ni a declararla. En contraste, SaldoInsuficienteException deriva de Exception, siendo así una excepción checked. Por esta razón, quien llama al método retirar() debe manejarla usando try-catch o declarar su propagación con throws.

### 3.- Si en el main colocas catch (Exception e) antes de catch (SaldoInsuficienteException e), ¿qué sucede?
- Produces un error de compilación porque Exception es la clase base de SaldoInsuficienteException. El primer catch también captura excepciones del segundo, lo que hace que este último sea inalcanzable. Deben ordenarse de lo general a lo específico.

### 4.- ¿Por qué la clase no debe incluir un método setSaldo()?
- Porque permitiría modificar directamente el saldo sin respetar las validaciones o normas del negocio. El saldo debe estar protegido mediante encapsulamiento y debe modificarse únicamente a través de operaciones bancarias.

### 5.- Cuando el constructor lanza IllegalArgumentException, ¿la variable en el main queda con un objeto parcialmente creado? Explica qué ocurre con la expresión new.
- No, el constructor lanza esa excepción, lo que interrumpe su ejecución y la expresión new no se completa correctamente, por lo que la referencia del objeto no se asigna a la variable en el main.
- Si la excepción es manejada mediante un try-catch, el programa puede continuar después de dicho bloque, sin utilizar la construcción del objeto que falló. 
