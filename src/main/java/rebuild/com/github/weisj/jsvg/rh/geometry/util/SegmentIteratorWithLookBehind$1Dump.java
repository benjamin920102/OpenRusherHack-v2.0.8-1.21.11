package rebuild.com.github.weisj.jsvg.rh.geometry.util;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$1.class
public final class SegmentIteratorWithLookBehind$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER | ACC_SYNTHETIC, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$1", null, "java/lang/Object", null);

classWriter.visitSource("SegmentIteratorWithLookBehind.java", null);

classWriter.visitOuterClass("com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind", null, null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
