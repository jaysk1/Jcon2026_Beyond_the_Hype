import jdk.incubator.vector.*;
import java.util.Arrays;

public class VectorDemo {

    static final VectorSpecies<Float> SPECIES = FloatVector.SPECIES_PREFERRED;

    static void vectorSum(float[] a, float[] b, float[] res) {
        for (int i = 0; i < a.length; i += SPECIES.length()) {
            FloatVector va = FloatVector.fromArray(SPECIES, a, i);
            FloatVector vb = FloatVector.fromArray(SPECIES, b, i);
            FloatVector vc = va.add(vb);
            vc.intoArray(res, i);
        }
    }

    public static void main(String[] args) {
        float[] a   = {1.0f, 2.0f, 3.0f, 4.0f};
        float[] b   = {2.0f, 3.0f, 4.0f, 5.0f};
        float[] res = new float[a.length];

        vectorSum(a, b, res);

        System.out.println(Arrays.toString(res)); 
    }
}