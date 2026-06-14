# Reflexion — TDD en CartService

## Pregunta: Que hubiera pasado si hubiera escrito CartService completo antes de las pruebas? Que habria perdido?

Si hubiera escrito todo el codigo de CartService primero y las pruebas despues,
habria perdido lo siguiente:

1. **Claridad en los requisitos**: Al escribir las pruebas primero me vi obligado
   a entender exactamente que debia hacer cada metodo antes de implementarlo.
   Sin ese paso habria hecho suposiciones incorrectas sobre el comportamiento esperado.

2. **Confirmacion de que las pruebas realmente validan algo**: Con TDD cada prueba
   fallo primero (RED), lo que confirma que la prueba detecta ausencia de codigo.
   Si hubiera escrito el codigo primero, nunca sabria si mis pruebas son utiles
   o si simplemente pasan porque si.

3. **Diseno mas limpio**: El ciclo Refactor me permitio mejorar el codigo
   (por ejemplo, extraer las constantes DISCOUNT_RATE y DISCOUNT_THRESHOLD)
   sin miedo a romper nada, porque las pruebas actuan como red de seguridad.

4. **Confianza**: Con 9 pruebas en verde se con certeza que las 9 reglas
   de negocio estan implementadas correctamente. Sin pruebas, solo tendria fe
   en que el codigo funciona.