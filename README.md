# Actividad Firebase - Productos

App Android (Jetpack Compose) con 2 pantallas:

1. Lista de productos (`id`, `nombre`, `cantidad`, `precio`)
2. Formulario para crear producto

Los datos se guardan y leen desde **Cloud Firestore** (coleccion `products`).

## Configuracion Firebase (obligatoria)

1. Crea un proyecto en Firebase.
2. Registra la app Android con `applicationId`: `com.teach.actividadfirebase`.
3. Descarga `google-services.json` y colocalo en:

`app/google-services.json`

4. En Firebase Console, habilita **Cloud Firestore**.

## Estructura principal

- `app/src/main/java/com/teach/actividadfirebase/MainActivity.kt`: navegacion entre pantallas.
- `app/src/main/java/com/teach/actividadfirebase/data/Product.kt`: modelo.
- `app/src/main/java/com/teach/actividadfirebase/data/ProductRepository.kt`: acceso Firestore.
- `app/src/main/java/com/teach/actividadfirebase/ui/ProductViewModel.kt`: estado y logica.
- `app/src/main/java/com/teach/actividadfirebase/ui/screens/ProductListScreen.kt`: pantalla lista.
- `app/src/main/java/com/teach/actividadfirebase/ui/screens/CreateProductScreen.kt`: formulario.

## Probar rapido

```powershell
.\gradlew.bat :app:assembleDebug
```

Si falta `google-services.json`, el build fallara hasta que lo agregues.

