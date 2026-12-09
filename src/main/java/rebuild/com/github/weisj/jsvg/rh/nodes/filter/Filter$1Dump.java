package rebuild.com.github.weisj.jsvg.rh.nodes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/filter/Filter$1.class
public final class Filter$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER | ACC_SYNTHETIC, "com/github/weisj/jsvg/rh/nodes/filter/Filter$1", null, "java/lang/Object", null);

classWriter.visitSource("Filter.java", null);

classWriter.visitOuterClass("com/github/weisj/jsvg/rh/nodes/filter/Filter", null, null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/Filter$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
