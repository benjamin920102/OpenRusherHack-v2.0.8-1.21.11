package rebuild.com.github.weisj.jsvg.rh.geometry.util;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment.class
public final class SegmentIteratorWithLookBehind$SegmentDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", null, "java/lang/Object", null);

classWriter.visitSource("SegmentIteratorWithLookBehind.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind", "Segment", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "xStart", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "yStart", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "xEnd", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "yEnd", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC, "moveHappened", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(FFFF)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(169, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(170, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "xStart", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(171, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "yStart", "F");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(172, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "xEnd", "F");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(173, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "yEnd", "F");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(174, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("xStart", "F", null, label0, label6, 1);
methodVisitor.visitLocalVariable("yStart", "F", null, label0, label6, 2);
methodVisitor.visitLocalVariable("xEnd", "F", null, label0, label6, 3);
methodVisitor.visitLocalVariable("yEnd", "F", null, label0, label6, 4);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "length", "()D", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(177, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "xStart", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "yStart", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "xEnd", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "yEnd", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lineLength", "(DDDD)D", false);
methodVisitor.visitInsn(DRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment;", null, label0, label1, 0);
methodVisitor.visitMaxs(8, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(182, label0);
methodVisitor.visitLdcInsn("[%.2f,%.2f] -> [%.2f,%.2f] (moved: %b)");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "java/lang/Object");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "xStart", "F");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "yStart", "F");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "xEnd", "F");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "yEnd", "F");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "moveHappened", "Z");
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/String", "format", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment;", null, label0, label1, 0);
methodVisitor.visitMaxs(5, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_SYNTHETIC, "<init>", "(FFFFLcom/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$1;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(161, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment", "<init>", "(FFFF)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$Segment;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x0", "F", null, label0, label1, 1);
methodVisitor.visitLocalVariable("x1", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("x2", "F", null, label0, label1, 3);
methodVisitor.visitLocalVariable("x3", "F", null, label0, label1, 4);
methodVisitor.visitLocalVariable("x4", "Lcom/github/weisj/jsvg/rh/geometry/util/SegmentIteratorWithLookBehind$1;", null, label0, label1, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
