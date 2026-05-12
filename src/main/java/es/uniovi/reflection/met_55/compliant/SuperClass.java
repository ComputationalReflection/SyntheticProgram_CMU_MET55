package es.uniovi.reflection.met_55.compliant;

public class SuperClass {
    private short[] shortArrayValue = new short[]{};

    protected short[] getShortArrayValue() {
        return this.shortArrayValue;
    }

    public static short[] getNullToShortArrayValue_StaticMethod() {
        return new short[0];
    }
}
