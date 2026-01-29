package P03_Clases.FabricaDeWidgets;

public class Fabrica {
        private int widgetsnumbers;

        public Fabrica(int number) {
            this.widgetsnumbers = number;
        }

        public void setWidgetsnumbers(int widgetsnumbers) {
            this.widgetsnumbers = widgetsnumbers;
        }

        public int getWidgetsnumbers(){
            //640 widgets=4
            return widgetsnumbers/160;
        }
}
