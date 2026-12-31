slint::slint! {
    import { LineEdit, Button } from "std-widgets.slint";

    export component App inherits Window {
        background: #0832ff;
        VerticalLayout {
            alignment: center;
            padding: 32px;
            spacing: 16px;
            HorizontalLayout {
                alignment: center;
                Rectangle {
                    width: 180px;
                    height: 180px;
                    Path {
                        viewbox-width: 1024; viewbox-height: 1024; fill: #d6dfff;
                        commands: "M435 190 L555 386 L350 443 Z";
                    }
                    Path {
                        viewbox-width: 1024; viewbox-height: 1024; fill: #b9c8ff;
                        commands: "M395 600 L505 722 L420 815 Z";
                    }
                    Path {
                        viewbox-width: 1024; viewbox-height: 1024; fill: white;
                        commands: "M115 510 L825 310 L910 345 L800 372 L605 840 L395 600 Z";
                    }
                }
            }
            Text { text: "FlyGram"; color: white; font-size: 32px; horizontal-alignment: center; }
            phone := LineEdit { placeholder-text: "+7 900 000-00-00"; input-type: text; }
            Button {
                text: "Продолжить";
                clicked => { note.text = "Вход подключим на следующем шаге"; }
            }
            note := Text { color: white; horizontal-alignment: center; wrap: word-wrap; }
        }
    }
}

#[cfg(target_os = "android")]
#[unsafe(no_mangle)]
fn android_main(app: slint::android::AndroidApp) {
    slint::android::init(app).unwrap();
    App::new().unwrap().run().unwrap();
}
