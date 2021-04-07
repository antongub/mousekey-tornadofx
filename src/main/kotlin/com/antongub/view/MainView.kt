package com.antongub.view

import com.antongub.Styles
import dorkbox.systemTray.SystemTray
import javafx.event.EventHandler
import javafx.scene.image.Image
import tornadofx.*


class MainView : View("Mousekey") {
    override val root = vbox {
        initApplicationIcon();
        primaryStage.setResizable(false);


//        System.setProperty("java.awt.headless", "false");
//        if (!java.awt.SystemTray.isSupported()) {
//            System.out.println("SystemTray is not supported");
//        }


//        val systemTray: SystemTray = SystemTray.get() ?: throw RuntimeException("Unable to load SystemTray!")



        prefWidth = 440.0
        prefHeight = 700.0
        maxWidth = 440.0
        maxHeight = 700.0

        stackpane {
            style {
                backgroundColor += c("#0000B8")
            }
            hbox {

                imageview("MouseKeyIcon.png") {
                    scaleX = .50
                    scaleY = .50
                }
                label("MouseKey") { addClass(Styles.heading) }

                group {
                    style {
                        backgroundColor += c("red")
                    padding = CssBox(top = 20.px, left = 20.px, right = 20.px, bottom = 20.px)
                    }
                    imageview("settings.png") {
                        onMousePressed = EventHandler {
                            print("asd")
                            style {
                                opacity = .50
                            }
                        }
                        onMouseReleased = EventHandler {
                            style {
                                opacity = 1.00
                            }
                        }
                        onMouseEntered = EventHandler {
                            style {
                                opacity = 0.20
                            }
                        }
                        onMouseExited = EventHandler {
                            style {
                                opacity = 1.00
                            }
                        }
                    }
                }
            }
//            val img : Node = imageview("settings.png")
//            button("Settings", img) {
//                action {
//                    replaceWith(SettingsView::class, ViewTransition.Slide(0.3.seconds, ViewTransition.Direction.LEFT))
//                }
//            }
        }
//
//        tilepane {
//            button("DrawView2") {
//                setOnAction {
//                    with(modalStage) { this?.isFullScreen = true }
//                    // replaceWith(Draw2View::class)
//                    tornadofx.find(Draw2View::class).openWindow(StageStyle.TRANSPARENT)
//                }
//            }
//
//            button("+") {
//                action {
//                    createNewMouseKey()
//                }
//            }
//            label("Create a new Key")
//            style {
//                backgroundColor += c("#ff0000")
//            }
//        }
//
//
//        tilepane {
//            label("Mouse")
//            label("Key")
//            button("Configure")
//        }
    }

    fun initApplicationIcon() {
        val inputStream = MainView::class.java.getResourceAsStream("/MouseKeyIcon.png");
        if (inputStream != null) {
            val image: Image = Image(inputStream);
            primaryStage.getIcons().add(image);
        }
    }
}
