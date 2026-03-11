package org.simpleprogram;


public class StringType {

    void stringBuffer() {

        StringBuffer name = new StringBuffer("ranjith");
        System.out.println(name);
        System.out.println(System.identityHashCode(name));

        name = name.append(",Have got the phone");
        System.out.println(name);
        System.out.println(System.identityHashCode(name));

        System.out.println();
    }

    void stringBuilder() {

        StringBuilder word = new StringBuilder("ranjith");
        System.out.println(word);
        System.out.println(System.identityHashCode(word));

        word = word.append(",Have got the phone");
        System.out.println(word);
        System.out.println(System.identityHashCode(word));
    }

    public static void main(String[] args) {

        StringType st = new StringType();
        st.stringBuffer();
        st.stringBuilder();
    }
}
