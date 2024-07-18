public class Tv extends Electrodomestico{

    private int canal;
    private int volume;
    private int tamanhoFixo;
    private ColunaSom colunaSom;

    public Tv() {
        super();
    }

    public Tv(String marca, int potenciaMax, boolean estado, int canal, int volume, int tamanhoFixo, ColunaSom colunaSom) {
        super(marca, potenciaMax, estado);
        this.canal = canal;
        this.volume = volume;
        this.tamanhoFixo = tamanhoFixo;
    }

    public Tv(String marca, int potenciaMax, boolean estado, Tv tv) {
        super(marca, potenciaMax, estado);
        this.canal = tv.canal;
        this.volume = tv.volume;
        this.tamanhoFixo = tv.tamanhoFixo;
    }

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        this.canal = canal;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public int getTamanhoFixo() {
        return tamanhoFixo;
    }

    public void setTamanhoFixo(int tamanhoFixo) {
        this.tamanhoFixo = tamanhoFixo;
    }

    public ColunaSom getColunaSom() {
        return colunaSom;
    }

    public void setColunaSom(ColunaSom colunaSom) {
        this.colunaSom = colunaSom;
    }


    //Consumo de Tv com ou sem coluna de som ligado
    @Override
    public int consumo(){

        if(!colunaSom.isEstado()){
            return getPotenciaMax();
        }else{
            return getPotenciaMax()+getColunaSom().getPotencia();
        }
    }


    @Override
    public String toString() {
        return "Tv{" +
                "canal=" + canal +
                ", volume=" + volume +
                ", tamanhoFixo=" + tamanhoFixo +
                ", colunaSom=" + colunaSom +
                '}';
    }
}
