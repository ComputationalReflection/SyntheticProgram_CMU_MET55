package es.uniovi.reflection.met_55.noncompliant;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.TreeSet;
import java.util.Queue;
import java.util.Vector;
import java.util.Deque;
import java.util.Optional;
import java.util.Random;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import es.uniovi.reflection.met_55.ClassA;
import es.uniovi.reflection.met_55.CustomAbstractList;
import es.uniovi.reflection.met_55.CustomList;
import es.uniovi.reflection.met_55.Colour;

public class MET_55_Noncompliant<U> extends SuperClass{
    private int[] intArrayValue;
    private String[] stringArrayValue = null;

    public int[] getUnidimensionalArray() {
        return null;
    }

    public Double[][] getTwoDimensionalArray() {
        return null;
    }

    public ClassA[][][] getMultidimensionalArray() {
        return null;
    }

    public List<String>[][][][] getIrregularArray() {
        return null;
    }

    public <T> T[] getAnyArray(T var) {
        return null;
    }

    public List<Optional<String>> getListOpt(){
        return null;
    }

    public List<Object> getObjectsList() {
        return null;
    }

    public List<U> getUsList() {
        return null;
    }

    public ArrayList getRawList() {
        return null;
    }

    public <T> TreeSet<T> getTreeSet() {
        return null;
    }

    public Queue<?> getQueue() {
        return null;
    }

    public Vector<byte[][]> getVector() {
        return null;
    }

    public Deque<List<ClassA>> getStack() {
        return null;
    }

    public CustomAbstractList<Integer> getCustomAbstractList() {
        return null;
    }

    public CustomList<ClassA> getCustomList() {
        return null;
    }

//    public short[] getNullValueByMethodFromSuperclass() {
//        return getShortArrayValue();
//    }

    public short[] getNullValueByMethodFromStaticMethod() {
        return SuperClass.getNullToShortArrayValue_StaticMethod();
    }

    public ClassA[] getNullValueByOtherMethod() {
        return this.getNull();
    }

    public ClassA[] getNull() {
        return null;
    }

    public ClassA[] getPossibleNullValueByOtherMethod() {
        return MET_55_Noncompliant.getPossibleNull();
    }

    public static ClassA[] getPossibleNull() {
        Random random = new Random();
        int number = random.nextInt(2); // Generates 0 or 1

        if (number == 0) {
            return null;
        }
        return new ClassA[0];
    }

    public Byte[] getValueWithTernaryOperator1() {
        return true ? new Byte[]{} : null;
    }

    public Byte[] getValueWithTernaryOperator2() {
        return true ? null : null;
    }

    public int[] getValueWithIfElse() {
        if ("JOJ".contains("JK"))
            return null;
        else
            return "LMLM".length() == 3 ? null : new int[] {};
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
                return null;
        }
    }

    public Colour[] getValueWithLoop() {
        for (int i = 1; i < 5; i++) {
            return null;
        }
        return new Colour[0];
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
            return null;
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
        return null;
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
                return null;
            else
                return "LMLM".length() == 3 ? null : new String[] {};

        } catch (ParseException e) {
            return null;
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

        return null;
    }
}
