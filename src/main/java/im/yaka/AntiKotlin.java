package im.yaka;

import sun.misc.Unsafe;

import java.lang.reflect.Field;


/**
 * @author a114
 */
@SuppressWarnings({"removal", "all"})
public class AntiKotlin {

    
    /**
     * Returns if the kotlin dependencies was loaded by the current thread's classloader.
     */
    public static boolean check$bool(){
        try {
            // Shit annotation comes with binary data
            Class.forName("kotlin.Metadata"   );
            // Shit
            Class.forName("kotlin.Lazy"       );
            Class.forName("kotlin.LazyKt"     );
            // Java math proxy
            Class.forName("kotlin.math.MathKt");
            return true;
        }
        catch (ClassNotFoundException t){
            return false;
        }
    }

    public static void crashOnKotlinDetected(){
        if(check$bool()){
            System.out.println("Sorry, this program cannot run with kotlin!");
            Util.crash();
        }
    }


    public static class Util {
        public static void crash(){
            try {
                Field unsafeField = Unsafe.class.getDeclaredField("theUnsafe");
                Unsafe unsafe = (Unsafe) unsafeField.get(null);
                unsafe.putAddress(1,1);
            } catch (Throwable t) {
                halt();
            }
            halt();
        }
        private static void halt(){
            // Add shutdown hook for halt
            Runtime.getRuntime().addShutdownHook(new Thread(Util::halt));
            // Halt
            Runtime.getRuntime().halt(0);
            // WTF
            System.exit(0);
        }
    }
}
