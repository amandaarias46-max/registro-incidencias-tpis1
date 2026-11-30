
package com.example.registroincidencias

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.registroincidencias.ui.theme.RegistroIncidenciasTheme
import java.util.Locale
import kotlin.math.sqrt

class MainActivity : ComponentActivity() {

    private val tag = "TPIS1_LIFECYCLE"

    // Una única instancia de la base de datos
    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "incidencias_db"
        ).build()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d(tag, "onCreate")

        setContent {
            RegistroIncidenciasTheme {
                RegistroIncidenciasApp(database)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "onResume")
    }

    override fun onPause() {
        Log.d(tag, "onPause")
        super.onPause()
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag, "onStop")
    }

    override fun onDestroy() {
        Log.d(tag, "onDestroy")
        super.onDestroy()
    }
}

@Composable
fun RegistroIncidenciasApp(
    database: AppDatabase
) {

    // Conexión del ViewModel con Room
    val factory = remember(database) {
        IncidenciaViewModelFactory(
            database.incidenciaDao()
        )
    }

    val vm: IncidenciaViewModel = viewModel(
        factory = factory
    )

    // Estados del ViewModel
    val titulo = vm.titulo
    val descripcion = vm.descripcion
    val prioridad = vm.prioridad

    // Lista observable de incidencias guardadas
    val incidencias by vm.incidencias.collectAsState()

    var mensaje by rememberSaveable {
        mutableStateOf("Aún no hay reporte creado")
    }

    val context = LocalContext.current
    val activity = context as? ComponentActivity

    // Configuración del acelerómetro
    val sensorManager = remember(context) {
        context.getSystemService(
            Context.SENSOR_SERVICE
        ) as SensorManager
    }

    val accelerometer = remember(sensorManager) {
        sensorManager.getDefaultSensor(
            Sensor.TYPE_ACCELEROMETER
        )
    }

    var valorX by remember { mutableStateOf(0f) }
    var valorY by remember { mutableStateOf(0f) }
    var valorZ by remember { mutableStateOf(0f) }

    var estadoSensor by remember {
        mutableStateOf("Esperando lectura del sensor...")
    }

    var interpretacion by remember {
        mutableStateOf(
            "Esperando datos para interpretar el movimiento"
        )
    }

    // Control del ciclo de vida del acelerómetro
    DisposableEffect(accelerometer, activity) {

        if (accelerometer == null) {

            estadoSensor = "Acelerómetro no disponible"
            interpretacion =
                "Este dispositivo no cuenta con el sensor requerido."

            onDispose { }

        } else if (activity == null) {

            estadoSensor = "Esperando un dispositivo compatible"
            interpretacion =
                "Ejecuta la aplicación en un dispositivo Android."

            onDispose { }

        } else {

            var escuchando = false

            val listener = object : SensorEventListener {

                override fun onSensorChanged(event: SensorEvent) {

                    valorX = event.values[0]
                    valorY = event.values[1]
                    valorZ = event.values[2]

                    estadoSensor = "Acelerómetro funcionando"

                    val magnitud = sqrt(
                        valorX * valorX +
                                valorY * valorY +
                                valorZ * valorZ
                    )

                    interpretacion = if (
                        kotlin.math.abs(magnitud - 9.81f) > 2.0f
                    ) {
                        "Movimiento detectado"
                    } else {
                        "Teléfono relativamente estable"
                    }
                }

                override fun onAccuracyChanged(
                    sensor: Sensor?,
                    accuracy: Int
                ) {
                    // No se requiere ninguna acción.
                }
            }

            fun iniciarSensor() {
                if (!escuchando) {

                    escuchando = sensorManager.registerListener(
                        listener,
                        accelerometer,
                        SensorManager.SENSOR_DELAY_NORMAL
                    )

                    if (!escuchando) {
                        estadoSensor =
                            "No fue posible iniciar la lectura"
                    }
                }
            }

            fun detenerSensor() {
                if (escuchando) {
                    sensorManager.unregisterListener(listener)
                    escuchando = false
                }
            }

            val observer = LifecycleEventObserver { _, event ->
                when (event) {
                    Lifecycle.Event.ON_RESUME -> iniciarSensor()
                    Lifecycle.Event.ON_PAUSE -> detenerSensor()
                    else -> Unit
                }
            }

            activity.lifecycle.addObserver(observer)

            onDispose {
                activity.lifecycle.removeObserver(observer)
                detenerSensor()
            }
        }
    }

    // Interfaz principal
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Registro de incidencia",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Ingresa los datos de la incidencia.")

        Spacer(modifier = Modifier.height(24.dp))

        // Campo de título
        OutlinedTextField(
            value = titulo,
            onValueChange = {
                vm.actualizarTitulo(it)
            },
            label = { Text("Título") },
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences,
                imeAction = ImeAction.Next
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedLabelColor = Color(0xFF3F7BF7),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF3F7BF7)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Campo de descripción
        OutlinedTextField(
            value = descripcion,
            onValueChange = {
                vm.actualizarDescripcion(it)
            },
            label = { Text("Descripción") },
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences,
                imeAction = ImeAction.Next
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedLabelColor = Color(0xFF3F7BF7),
                unfocusedLabelColor = Color.Gray,
                cursorColor = Color(0xFF3F7BF7)
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Selecciona la prioridad:",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Selección de prioridad
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            listOf("Alta", "Media", "Baja").forEach { opcion ->

                Row(
                    modifier = Modifier.selectable(
                        selected = prioridad == opcion,
                        onClick = {
                            vm.actualizarPrioridad(opcion)
                        }
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    RadioButton(
                        selected = prioridad == opcion,
                        onClick = {
                            vm.actualizarPrioridad(opcion)
                        }
                    )

                    Text(opcion)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Prioridad seleccionada: $prioridad",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Botón para guardar en Room
        Button(
            onClick = {

                if (titulo.isBlank() || descripcion.isBlank()) {

                    mensaje = "Ingresa el título y la descripción"

                } else {

                    vm.guardarIncidencia()
                    mensaje = "Incidencia guardada correctamente"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear reporte")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Botón para limpiar formulario
        Button(
            onClick = {
                vm.limpiarFormulario()
                mensaje = "Formulario limpio"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Limpiar formulario")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = mensaje,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Lista de incidencias recuperadas desde Room
        Text(
            text = "Incidencias registradas",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (incidencias.isEmpty()) {

            Text(
                text = "Todavía no hay incidencias guardadas.",
                style = MaterialTheme.typography.bodyMedium
            )

        } else {

            incidencias.forEach { incidencia ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "Incidencia #${incidencia.id}",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Título: ${incidencia.titulo}"
                        )

                        Text(
                            text = "Descripción: ${incidencia.descripcion}"
                        )

                        Text(
                            text = "Prioridad: ${incidencia.prioridad}"
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Diagnóstico del dispositivo
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Diagnóstico del dispositivo",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Sensor utilizado: acelerómetro",
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Disponibilidad y estado: $estadoSensor"
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Interpretación: $interpretacion",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Lecturas del sensor (m/s²)",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Eje X: ${
                        String.format(Locale.US, "%.2f", valorX)
                    }"
                )

                Text(
                    text = "Eje Y: ${
                        String.format(Locale.US, "%.2f", valorY)
                    }"
                )

                Text(
                    text = "Eje Z: ${
                        String.format(Locale.US, "%.2f", valorZ)
                    }"
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "La interpretación se basa en la magnitud " +
                            "de la aceleración, incluida la gravedad."
                )
            }
        }
    }
}
