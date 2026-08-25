# Taller 1: Principios SOLID en Java (POO) - Interactivo 🎮

Este proyecto contiene implementaciones **completamente interactivas** en Java para cada uno de los 5 principios **SOLID**, comparando en cada caso:
1. **Versión SIN el principio (Violación):** Demuestra problemas de acoplamiento, fallos en tiempo de ejecución o fragilidad al pedir datos al usuario.
2. **Versión CON el principio (Solución):** Demuestra la refactorización adecuada aplicando buenas prácticas de Programación Orientada a Objetos (POO).

---

## 🚀 Inicio Rápido (Menú Interactivo General)

Puedes compilar y abrir el **Menú Interactivo General** para explorar y probar todos los principios en un solo lugar:

### 1. Compilar todo el proyecto
```powershell
javac -d bin (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
```

### 2. Ejecutar el Menú Principal Interactivo
```powershell
java -cp bin App
```

---

## 📂 Ejecución Individual por Principio

También puedes interactuar directamente con el programa específico de cada principio:

### **1. S - Single Responsibility Principle (SRP)**
*Pide al usuario cliente, porcentaje de impuesto e ingresar productos con sus precios de forma dinámica.*
- **Sin SRP (Violación):** `java -cp bin srp.sin_srp.Main`
- **Con SRP (Aplicado):** `java -cp bin srp.con_srp.Main`

### **2. O - Open/Closed Principle (OCP)**
*Permite ingresar el monto a pagar y elegir el método de pago (Tarjeta, PayPal o Cripto añadido sin modificar el procesador).*
- **Sin OCP (Violación):** `java -cp bin ocp.sin_ocp.Main`
- **Con OCP (Aplicado):** `java -cp bin ocp.con_ocp.Main`

### **3. L - Liskov Substitution Principle (LSP)**
*Permite definir montos a retirar y comprobar en vivo cómo una cuenta a plazo fijo rompe el contrato en la versión sin LSP vs la seguridad de tipos en la versión con LSP.*
- **Sin LSP (Violación):** `java -cp bin lsp.sin_lsp.Main`
- **Con LSP (Aplicado):** `java -cp bin lsp.con_lsp.Main`

### **4. I - Interface Segregation Principle (ISP)**
*Permite seleccionar el dispositivo (básico o multifuncional) y la acción (imprimir, escanear, fax) para experimentar en vivo el error de interfaces sobrecargadas.*
- **Sin ISP (Violación):** `java -cp bin isp.sin_isp.Main`
- **Con ISP (Aplicado):** `java -cp bin isp.con_isp.Main`

### **5. D - Dependency Inversion Principle (DIP)**
*Permite ingresar los datos del pedido y elegir el canal de notificación a inyectar (Email, SMS, WhatsApp).*
- **Sin DIP (Violación):** `java -cp bin dip.sin_dip.Main`
- **Con DIP (Aplicado):** `java -cp bin dip.con_dip.Main`

---

## 📁 Estructura del Proyecto

```text
src/
├── App.java                           # Menú principal interactivo de consola
├── srp/                               # 1. Single Responsibility Principle
│   ├── sin_srp/ (Factura.java, Main.java)
│   └── con_srp/ (Factura.java, Item.java, FacturaRepositorio.java, FacturaImpresora.java, Main.java)
├── ocp/                               # 2. Open/Closed Principle
│   ├── sin_ocp/ (ProcesadorPagos.java, TipoPago.java, Main.java)
│   └── con_ocp/ (MetodoPago.java, PagoTarjetaCredito.java, PagoPayPal.java, PagoCriptomoneda.java, ProcesadorPagos.java, Main.java)
├── lsp/                               # 3. Liskov Substitution Principle
│   ├── sin_lsp/ (CuentaBancaria.java, CuentaAhorro.java, CuentaPlazoFijo.java, CajeroAutomatico.java, Main.java)
│   └── con_lsp/ (Cuenta.java, CuentaRetirable.java, CuentaAhorro.java, CuentaPlazoFijo.java, CajeroAutomatico.java, Main.java)
├── isp/                               # 4. Interface Segregation Principle
│   ├── sin_isp/ (DispositivoMultifuncion.java, ImpresoraSimple.java, ImpresoraAvanzada.java, Main.java)
│   └── con_isp/ (Imprimible.java, Escaneable.java, Faxeable.java, ImpresoraSimple.java, ImpresoraMultifuncional.java, Main.java)
└── dip/                               # 5. Dependency Inversion Principle
    ├── sin_dip/ (ServicioEmail.java, NotificadorPedido.java, Main.java)
    └── con_dip/ (CanalNotificacion.java, NotificacionEmail.java, NotificacionSMS.java, NotificacionWhatsApp.java, NotificadorPedido.java, Main.java)
```

---

## 📖 Explicación Detallada de los Ejercicios

A continuación se explica a fondo cada principio, el problema planteado, el por qué de la violación en la versión `sin_*` y cómo se resolvió correctamente en la versión `con_*`.

---

### 1. S - Single Responsibility Principle (Principio de Responsabilidad Única)
> *"Una clase debe tener una, y solo una, razón para cambiar."*

#### 📌 Problema: Sistema de Facturación y Emisión de Comprobantes
- **En la versión SIN SRP (`srp.sin_srp.Factura`):**
  - La clase `Factura` asume **tres responsabilidades** totalmente dispares:
    1. **Lógica de negocio y cálculo:** Subtotal, impuestos y total.
    2. **Persistencia de datos:** Guardar la factura en la base de datos (`guardarEnBaseDeDatos`).
    3. **Presentación/Formato:** Imprimir el recibo en consola (`imprimirFactura`).
  - **Consecuencias negativas:** Si la empresa decide cambiar de base de datos relacional a MongoDB, o si mercadeo solicita cambiar el diseño del recibo (o exportar a PDF/HTML), se tiene que modificar la clase `Factura`, arriesgando dañar la lógica de cálculo financiero.
- **En la versión CON SRP (`srp.con_srp`):**
  - Se dividieron las responsabilidades en clases con un único propósito:
    - `Factura`: Únicamente maneja los datos de la venta y calcula los totales.
    - `FacturaRepositorio`: Especializada exclusivamente en la persistencia (almacenamiento en base de datos).
    - `FacturaImpresora`: Especializada en el formato visual y salida por consola.
  - **Beneficio:** Alta cohesión, bajo acoplamiento y facilidad para hacer pruebas unitarias aisladas.

---

### 2. O - Open/Closed Principle (Principio de Abierto/Cerrado)
> *"Las entidades de software deben estar abiertas para su extensión, pero cerradas para su modificación."*

#### 📌 Problema: Procesamiento de Pagos en Comercio Electrónico
- **En la versión SIN OCP (`ocp.sin_ocp.ProcesadorPagos`):**
  - La clase `ProcesadorPagos` utiliza sentencias condicionales `switch (tipo)` o `if-else` acopladas a un enum fijo (`TipoPago`).
  - **Consecuencias negativas:** Cada vez que el negocio requiere agregar un nuevo medio de pago (como Criptomonedas, PSE, Apple Pay), es obligatorio abrir y alterar el código fuente de `ProcesadorPagos` y el enum. Esto incrementa el riesgo de introducir bugs (regresiones) en métodos de pago que ya funcionaban bien.
- **En la versión CON OCP (`ocp.con_ocp`):**
  - Se define una abstracción: la interfaz `MetodoPago` con el método `procesarPago(double monto)`.
  - Cada método de pago (`PagoTarjetaCredito`, `PagoPayPal`, `PagoCriptomoneda`) implementa dicha interfaz de forma autónoma.
  - La clase `ProcesadorPagos` recibe polimórficamente cualquier `MetodoPago` y lo ejecuta sin importarle los detalles técnicos internos.
  - **Beneficio:** Se pueden agregar 50 nuevos métodos de pago creando nuevas clases sin tener que modificar una sola línea de `ProcesadorPagos`.

---

### 3. L - Liskov Substitution Principle (Principio de Sustitución de Liskov)
> *"Los objetos de una subclase deben poder sustituir a los objetos de la clase base sin alterar el correcto funcionamiento del programa."*

#### 📌 Problema: Jerarquía de Cuentas Bancarias y Retiros en Cajeros
- **En la versión SIN LSP (`lsp.sin_lsp.CuentaPlazoFijo`):**
  - `CuentaPlazoFijo` hereda directamente de `CuentaBancaria`. Como la clase padre declara el método `retirar(double monto)`, la subclase se ve obligada a sobrescribirlo; pero como por ley o negocio no se puede retirar dinero antes del plazo acordado, lanza una excepción `throw new UnsupportedOperationException()`.
  - **Consecuencias negativas:** Cuando una clase cliente como `CajeroAutomatico` itera una lista polimórfica `List<CuentaBancaria>` invocando `retirar()`, el programa explota en tiempo de ejecución. La subclase violó el contrato que prometía la clase padre.
- **En la versión CON LSP (`lsp.con_lsp`):**
  - Se reestructura la jerarquía respetando la realidad del dominio:
    - `Cuenta` (Base): Contiene solo el comportamiento común a **todas** las cuentas (consultar saldo y depositar).
    - `CuentaRetirable` (Subclase abstracta): Añade el contrato del método `retirar(monto)`.
    - `CuentaAhorro` hereda de `CuentaRetirable`.
    - `CuentaPlazoFijo` hereda directamente de `Cuenta` (y maneja su propio flujo como `liquidarAlVencimiento()`).
    - `CajeroAutomatico` solo recibe `List<CuentaRetirable>`.
  - **Beneficio:** Garantía de tipos en tiempo de compilación. Cualquier subtipo de `CuentaRetirable` puede sustituir a su padre con total certeza de que el retiro funcionará sin excepciones.

---

### 4. I - Interface Segregation Principle (Principio de Segregación de Interfaces)
> *"Los clientes no deben ser forzados a depender de interfaces o métodos que no utilizan."*

#### 📌 Problema: Controladores de Dispositivos de Oficina
- **En la versión SIN ISP (`isp.sin_isp.DispositivoMultifuncion`):**
  - Se creó una interfaz "gorda" (*Fat Interface*) que obliga a implementar `imprimir()`, `escanear()` y `enviarFax()`.
  - **Consecuencias negativas:** Una impresora económica de gama de entrada (`ImpresoraSimple`), que solo tiene hardware de impresión, se ve forzada a implementar `escanear()` y `enviarFax()`. Al no tener dicha capacidad física, se ve obligada a dejar métodos vacíos o lanzar excepciones `UnsupportedOperationException`, engañando al cliente sobre sus verdaderas capacidades.
- **En la versión CON ISP (`isp.con_isp`):**
  - Se segregan las responsabilidades en interfaces pequeñas y específicas:
    - `Imprimible`: `void imprimir(String documento)`
    - `Escaneable`: `void escanear(String documento)`
    - `Faxeable`: `void enviarFax(String documento, String telefono)`
  - `ImpresoraSimple` implementa únicamente `Imprimible`.
  - `ImpresoraMultifuncional` implementa `Imprimible`, `Escaneable`, `Faxeable`.
  - **Beneficio:** Los componentes clientes dependen únicamente de los contratos que realmente consumen, evitando código basura y métodos no soportados.

---

### 5. D - Dependency Inversion Principle (Principio de Inversión de Dependencias)
> *"1. Los módulos de alto nivel no deben depender de módulos de bajo nivel; ambos deben depender de abstracciones."*
> *"2. Las abstracciones no deben depender de los detalles; los detalles deben depender de las abstracciones."*

#### 📌 Problema: Sistema de Notificaciones de Pedidos
- **En la versión SIN DIP (`dip.sin_dip.NotificadorPedido`):**
  - La clase de alto nivel `NotificadorPedido` (que maneja las reglas de negocio de pedidos) instancia directamente con `new ServicioEmail()` (módulo de bajo nivel de detalles SMTP).
  - **Consecuencias negativas:** Acoplamiento fuerte y rígido. Si la empresa desea cambiar las notificaciones a mensajes de texto (SMS) o WhatsApp, se debe modificar la lógica de negocio de `NotificadorPedido`. Además, imposibilita realizar pruebas unitarias con mocks o dobles de prueba.
- **En la versión CON DIP (`dip.con_dip`):**
  - Se introduce la abstracción `CanalNotificacion` (interfaz con `enviar(destinatario, mensaje)`).
  - Los módulos de bajo nivel (`NotificacionEmail`, `NotificacionSMS`, `NotificacionWhatsApp`) implementan dicha interfaz.
  - El módulo de alto nivel `NotificadorPedido` recibe la abstracción a través de su constructor (**Inyección de Dependencias**).
  - **Beneficio:** Desacoplamiento total. El negocio de pedidos no sabe ni le importa el protocolo técnico utilizado para notificar; los canales se pueden intercambiar dinámicamente en tiempo de ejecución.

