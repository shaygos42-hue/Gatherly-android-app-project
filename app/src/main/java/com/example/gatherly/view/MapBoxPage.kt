package com.example.gatherly.view

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.viewinterop.NoOpUpdate
import androidx.core.graphics.drawable.toBitmap
import androidx.navigation.NavHostController
import com.example.gatherly.LiveLocationTopBar
import com.example.gatherly.LocationService
import com.example.gatherly.MapBoxPageTopBar
import com.example.gatherly.R
import com.mapbox.geojson.Point
import com.mapbox.maps.CameraOptions
import com.mapbox.maps.MapView
import com.mapbox.maps.Style
import com.mapbox.maps.plugin.animation.flyTo
import com.mapbox.maps.plugin.annotation.annotations
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationManager
import com.mapbox.maps.plugin.annotation.generated.PointAnnotationOptions
import com.mapbox.maps.plugin.annotation.generated.createPointAnnotationManager
import com.mapbox.maps.plugin.gestures.addOnMapClickListener
import kotlinx.coroutines.launch

@Composable
fun MapBoxMap(
    modifier: Modifier = Modifier,
    onPointChange: (Point) -> Unit,
    point: Point?,
) {
    val context = LocalContext.current
    val marker = remember(context) {
        context.getDrawable(R.drawable.marker)!!.toBitmap()
    }
    var pointAnnotationManager: PointAnnotationManager? by remember {
        mutableStateOf(null)
    }
    AndroidView(
        factory = {
            MapView(it).also { mapView ->
                mapView.mapboxMap.loadStyleUri(Style.TRAFFIC_DAY)
                val annotationApi = mapView.annotations
                pointAnnotationManager = annotationApi.createPointAnnotationManager()

                mapView.mapboxMap.addOnMapClickListener { p ->
                    onPointChange(p)
                    true
                }
            }
        },
        update = { mapView ->
            if (point != null) {
                pointAnnotationManager?.let {
                    it.deleteAll()
                    val pointAnnotationOptions = PointAnnotationOptions()
                        .withPoint(point)
                        .withIconImage(marker)

                    it.create(pointAnnotationOptions)
                    mapView.mapboxMap
                        .flyTo(CameraOptions.Builder().zoom(16.0).center(point).build())
                }
            }
            NoOpUpdate
        },
        modifier = modifier
    )
}

@Composable
fun MapScreen(navController: NavHostController,) {
    MapBoxPageTopBar(navController) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            var point: Point? by remember {
                mutableStateOf(null)
            }
            var relaunch by remember {
                mutableStateOf(false)
            }
            val context = LocalContext.current
            val permissionRequest = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestMultiplePermissions(),
                onResult = { permissions ->
                    if (!permissions.values.all { it }) {
                        //handle permission denied
                    } else {
                        relaunch = !relaunch
                    }
                }
            )

            Column(
                modifier = Modifier
            ) {
                val borderWidth = 4.dp
                MapBoxMap(
                    onPointChange = { point = it },
                    point = point,
                    modifier = Modifier
                        .size(width = 450.dp, height = 630.dp)
                        .border(
                            BorderStroke(borderWidth, Color(0xff6082B6)),
                            //CircleShape
                        )
                        .padding(borderWidth)
                )

            }

            LaunchedEffect(key1 = relaunch) {
                try {
                    val location = LocationService().getCurrentLocation(context)
                    if (location != null) {
                        point = Point.fromLngLat(location.longitude, location.latitude)
                    }

                } catch (e: LocationService.LocationServiceException) {
                    when (e) {
                        is LocationService.LocationServiceException.LocationDisabledException -> {
                            //handle location disabled, show dialog or a snack-bar to enable location
                        }

                        is LocationService.LocationServiceException.MissingPermissionException -> {
                            permissionRequest.launch(
                                arrayOf(
                                    Manifest.permission.ACCESS_FINE_LOCATION,
                                    Manifest.permission.ACCESS_COARSE_LOCATION
                                )
                            )
                        }

                        is LocationService.LocationServiceException.NoNetworkEnabledException -> {
                            //handle no network enabled, show dialog or a snack-bar to enable network
                        }

                        is LocationService.LocationServiceException.UnknownException -> {
                            //handle unknown exception
                        }

                        else -> {}
                    }
                }
            }
        }
    }
}



@Composable
fun GetCurrentLocationUI() {

    var currentLocation by remember {
        mutableStateOf("")
    }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val permissionRequest = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = { permissions ->
            if (!permissions.values.all { it }) {
                //handle permission denied
            }
        }
    )
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically)
    ) {
        Button(
            onClick = {
                scope.launch {
                    try {
                        val location = LocationService().getCurrentLocation(context)
                        if (location != null) {
                            currentLocation =
                                "Latitude: ${location.latitude}, Longitude: ${location.longitude}"
                        }

                    } catch (e: LocationService.LocationServiceException) {
                        when (e) {
                            is LocationService.LocationServiceException.LocationDisabledException -> {
                                //handle location disabled, show dialog or a snack-bar to enable location
                            }

                            is LocationService.LocationServiceException.MissingPermissionException -> {
                                permissionRequest.launch(
                                    arrayOf(
                                        Manifest.permission.ACCESS_FINE_LOCATION,
                                        Manifest.permission.ACCESS_COARSE_LOCATION
                                    )
                                )
                            }

                            is LocationService.LocationServiceException.NoNetworkEnabledException -> {
                                //handle no network enabled, show dialog or a snack-bar to enable network
                            }

                            is LocationService.LocationServiceException.UnknownException -> {
                                //handle unknown exception
                            }

                            else -> {}
                        }
                    }
                }
            }
        ) {
            Text(text = "Get Current Location")
        }

        Text(text = currentLocation)
    }
}