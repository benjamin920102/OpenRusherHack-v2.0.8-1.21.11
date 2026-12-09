package rebuild.com.github.weisj.jsvg.rh.attributes.font;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/font/FontStyle$1.class
public final class FontStyle$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER | ACC_SYNTHETIC, "com/github/weisj/jsvg/rh/attributes/font/FontStyle$1", null, "java/lang/Object", null);

classWriter.visitSource("FontStyle.java", null);

classWriter.visitOuterClass("com/github/weisj/jsvg/rh/attributes/font/FontStyle", null, null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/FontStyle$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
