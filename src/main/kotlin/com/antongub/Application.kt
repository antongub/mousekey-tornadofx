package com.antongub

import com.antongub.view.MainView
import javafx.application.Platform
import javafx.stage.Stage
import tornadofx.App
import tornadofx.FX
import tornadofx.launch


class Application : App(MainView::class, Styles::class) {
    override fun start(stage: Stage) {
        super.start(stage)


        trayicon(resources.stream("/MouseKeyIcon.png")) {
            setOnMouseClicked(fxThread = true) {
                FX.primaryStage.show()
                FX.primaryStage.toFront()
            }

            menu("MyApp") {
                item("Show...") {
                    setOnAction(fxThread = true) {
                        FX.primaryStage.show()
                        FX.primaryStage.toFront()
                    }
                }
                item("Exit") {
                    setOnAction(fxThread = true) {
                        Platform.exit()
                    }
                }
            }
        }
    }
}

fun main() {
    launch<Application>()
}
