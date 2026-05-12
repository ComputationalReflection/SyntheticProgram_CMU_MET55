package es.uniovi.reflection.met_55.compliant;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.TreeSet;
import java.util.Queue;
import java.util.Vector;
import java.util.Deque;
import java.util.Optional;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.ArrayDeque;
import java.util.Random;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import es.uniovi.reflection.met_55.ClassA;
import es.uniovi.reflection.met_55.CustomAbstractList;
import es.uniovi.reflection.met_55.CustomList;
import es.uniovi.reflection.met_55.Colour;

public class MET_55_Compliant<U> extends SuperClass{
    private int[] intArrayValue = new int[] {};
    private String[] stringArrayValue = new String[0];

    public String getString(){
        return null;
    }

    public Optional<Character> getOptionalChar(){
        return null;
    }

    public ClassA getCustomClass(){
        return null;
    }

    public Iterable<String> getIterable() {
        return null;
    }

    public Map<Integer, String> getMap() {
        return null;
    }

    public ConcurrentHashMap<Short, List<List<String>>> getConcurrentHashMap() {
        return null;
    }

    public int[] getUnidimensionalArray() {
        return new int[] {};
    }

    public Double[][] getTwoDimensionalArray() {
        return new Double[0][0];
    }

    public ClassA[][][] getMultidimensionalArray() {
        return new ClassA[0][][];
    }

    public List<String>[][][][] getIrregularArray() {
        return (List<String>[][][][]) new List[1][2][3][4];
    }

    public <T> T[] getAnyArray(T var) {
        return (T[]) Array.newInstance(var.getClass(), 0);
    }

    public Optional<List<String>> getOpt(){
        return null;
    }

    public List<Object> getObjectsList() {
        return new LinkedList<Object>();
    }

    public List<U> getUsList() {
        return new ArrayList<>();
    }

    public List getRawList() {
        return Collections.emptyList();
    }

    public <T> TreeSet<T> getTreeSet() {
        return new TreeSet<>();
    }

    public Queue<?> getQueue() {
        return new LinkedList<>();
    }

    public Vector<byte[][]> getVector() {
        return new Vector<>();
    }

    public Deque<List<ClassA>> getStack() {
        return new ArrayDeque<>();
    }

    public CustomAbstractList<Integer> getCustomAbstractList() {
        return new CustomAbstractList<Integer>();
    }

    public CustomList<ClassA> getCustomList() {
        return new CustomList<ClassA>();
    }

    public int[] getValueByInstanceFieldWithManualInicialization() {
        return this.intArrayValue;
    }

    public String[] getValueByInstanceFieldNotInicializedToNull() {
        return this.stringArrayValue;
    }

    public short[] getNullValueByMethodFromSuperclass() {
        return getShortArrayValue();
    }

    public short[] getNullValueByMethodFromStaticMethod() {
        return SuperClass.getNullToShortArrayValue_StaticMethod();
    }

    public ClassA[] getValueByLocalVariable() {
        ClassA[] result = new ClassA[] {new ClassA(5), new ClassA(7)};
        return result;
    }

    public ClassA[] getNotNullValueByOtherMethod1() {
        return this.getNotNull1();
    }

    public ClassA[] getNotNull1() {
        return new ClassA[]{};
    }

    public ClassA[] getNotNullValueByOtherMethod2() {
        return MET_55_Compliant.getNotNull2();
    }

    public static ClassA[] getNotNull2() {
        Random random = new Random();
        int number = random.nextInt(2); // Generates 0 or 1

        if (number == 0) {
            return new ClassA[]{};
        }
        return new ClassA[0];
    }

    public Byte[] getValueWithTernaryOperator() {
        return true ? new Byte[0] : new Byte[]{};
    }

    public int[] getValueWithIfElse() {
        if ("JOJ".contains("JK"))
            return new int[]{};
        else
            return "LMLM".length() == 3 ? new int[] {} : new int[] {};
    }

    public List<Colour> getValueWithSwitch(Colour colour) {
        switch(colour){
            case RED:
            case GREEN:
                return new LinkedList<Colour>();
            case BLUE:
                return new ArrayList<Colour>();
            case YELLOW:
            default:
                return new CustomList<>();
        }
    }

    public Colour[] getValueWithLoop() {
        for (int i = 1; i < 5; i++) {
            return new Colour[]{};
        }
        return new Colour[0];
    }

    public double[] getValueWithoutSuccess() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static String[] splitDateWithExceptionManagement1(String dateStr) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat dayFormat = new SimpleDateFormat("dd");
        SimpleDateFormat monthFormat = new SimpleDateFormat("MM");
        SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");

        try {
            Date date = inputFormat.parse(dateStr);
            String day = dayFormat.format(date);
            String month = monthFormat.format(date);
            String year = yearFormat.format(date);
            return new String[] { day, month, year };
        } catch (ParseException e) {
            return new String[] {};
        }
    }

    public static String[] splitDateWithExceptionManagement2(String dateStr) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat dayFormat = new SimpleDateFormat("dd");
        SimpleDateFormat monthFormat = new SimpleDateFormat("MM");
        SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");

        try {
            Date date = inputFormat.parse(dateStr);
            String day = dayFormat.format(date);
            String month = monthFormat.format(date);
            String year = yearFormat.format(date);
            return new String[] { day, month, year };
        } catch (ParseException e) {
        }
        return new String[] {};
    }

    public static String[] splitDateWithExceptionManagement3(String dateStr) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat dayFormat = new SimpleDateFormat("dd");
        SimpleDateFormat monthFormat = new SimpleDateFormat("MM");
        SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");

        try {
            Date date = inputFormat.parse(dateStr);
            String day = dayFormat.format(date);
            String month = monthFormat.format(date);
            String year = yearFormat.format(date);
            if ("JOJ".contains("JK"))
                return new String[] {};
            else
                return "LMLM".length() == 3 ? new String[0] : new String[] {};

        } catch (ParseException e) {
            return new String[] {};
        }
    }

    public static String[] splitDateWithoutExceptionManagement(String dateStr) throws ParseException {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat dayFormat = new SimpleDateFormat("dd");
        SimpleDateFormat monthFormat = new SimpleDateFormat("MM");
        SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");

        Date date = inputFormat.parse(dateStr);
        String day = dayFormat.format(date);
        String month = monthFormat.format(date);
        String year = yearFormat.format(date);

        return new String[] {};
    }
}
