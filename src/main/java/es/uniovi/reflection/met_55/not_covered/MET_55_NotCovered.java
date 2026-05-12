package es.uniovi.reflection.met_55.not_covered;

import es.uniovi.reflection.met_55.ClassA;
import es.uniovi.reflection.met_55.Colour;
import es.uniovi.reflection.met_55.CustomAbstractList;
import es.uniovi.reflection.met_55.CustomList;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class MET_55_NotCovered<U> extends SuperClass {
    private int[] intArrayValue;
    private String[] stringArrayValue = null;

    public int[] getValueByInstanceFieldWithoutManualInicialization() {
        return this.intArrayValue;
    }

    public String[] getValueByInstanceFieldInicializedToNull() {
        return this.stringArrayValue;
    }

    //It can be solved trying [RETURN_EXP]->(id)<-[USED_BY | MODIFIED_BY | ASSIGNMENT_RHS | INIT_EXPR *]-(vd) and removing all nulls
    public ClassA[] getValueByLocalVariable() {
        ClassA[] result = null;
        return result;
    }
}
