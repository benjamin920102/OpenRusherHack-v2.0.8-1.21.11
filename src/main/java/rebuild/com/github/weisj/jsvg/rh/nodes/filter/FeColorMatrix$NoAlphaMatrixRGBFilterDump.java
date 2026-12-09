package rebuild.com.github.weisj.jsvg.rh.nodes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter.class
public final class FeColorMatrix$NoAlphaMatrixRGBFilterDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", null, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$AffineRGBImageFilter", null);

classWriter.visitSource("FeColorMatrix.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix", "NoAlphaMatrixRGBFilter", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$AffineRGBImageFilter", "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix", "AffineRGBImageFilter", ACC_PRIVATE | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "r1", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "r2", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "r3", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "g1", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "g2", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "g3", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "b1", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "b2", "D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "b3", "D", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(DDDDDDDDD)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(222, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$AffineRGBImageFilter", "<init>", "(Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$1;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(223, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "r1", "D");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(224, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "r2", "D");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(225, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "r3", "D");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(226, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "g1", "D");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(227, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "g2", "D");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(228, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "g3", "D");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(229, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 13);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "b1", "D");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(230, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 15);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "b2", "D");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(231, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 17);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "b3", "D");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(232, label10);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("r1", "D", null, label0, label11, 1);
methodVisitor.visitLocalVariable("r2", "D", null, label0, label11, 3);
methodVisitor.visitLocalVariable("r3", "D", null, label0, label11, 5);
methodVisitor.visitLocalVariable("g1", "D", null, label0, label11, 7);
methodVisitor.visitLocalVariable("g2", "D", null, label0, label11, 9);
methodVisitor.visitLocalVariable("g3", "D", null, label0, label11, 11);
methodVisitor.visitLocalVariable("b1", "D", null, label0, label11, 13);
methodVisitor.visitLocalVariable("b2", "D", null, label0, label11, 15);
methodVisitor.visitLocalVariable("b3", "D", null, label0, label11, 17);
methodVisitor.visitMaxs(3, 19);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "isLinear", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(236, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "filterRGB", "(III)I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(241, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "getRGB", "(I)[I", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(243, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(IALOAD);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(244, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IALOAD);
methodVisitor.visitVarInsn(ISTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(245, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IALOAD);
methodVisitor.visitVarInsn(ISTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(247, label4);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "r1", "D");
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "r2", "D");
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "r3", "D");
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DADD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ColorUtil", "toRgbRange", "(D)I", false);
methodVisitor.visitInsn(IASTORE);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(248, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "g1", "D");
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "g2", "D");
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "g3", "D");
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DADD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ColorUtil", "toRgbRange", "(D)I", false);
methodVisitor.visitInsn(IASTORE);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(249, label6);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "b1", "D");
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "b2", "D");
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "b3", "D");
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitInsn(DADD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ColorUtil", "toRgbRange", "(D)I", false);
methodVisitor.visitInsn(IASTORE);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(251, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "pack", "([I)I", false);
methodVisitor.visitInsn(IRETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("x", "I", null, label0, label8, 1);
methodVisitor.visitLocalVariable("y", "I", null, label0, label8, 2);
methodVisitor.visitLocalVariable("rgb", "I", null, label0, label8, 3);
methodVisitor.visitLocalVariable("argb", "[I", null, label1, label8, 4);
methodVisitor.visitLocalVariable("r", "I", null, label2, label8, 5);
methodVisitor.visitLocalVariable("g", "I", null, label3, label8, 6);
methodVisitor.visitLocalVariable("b", "I", null, label4, label8, 7);
methodVisitor.visitMaxs(8, 8);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_SYNTHETIC, "<init>", "(DDDDDDDDDLcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$1;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(208, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(DLOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 7);
methodVisitor.visitVarInsn(DLOAD, 9);
methodVisitor.visitVarInsn(DLOAD, 11);
methodVisitor.visitVarInsn(DLOAD, 13);
methodVisitor.visitVarInsn(DLOAD, 15);
methodVisitor.visitVarInsn(DLOAD, 17);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter", "<init>", "(DDDDDDDDD)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$NoAlphaMatrixRGBFilter;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x0", "D", null, label0, label1, 1);
methodVisitor.visitLocalVariable("x1", "D", null, label0, label1, 3);
methodVisitor.visitLocalVariable("x2", "D", null, label0, label1, 5);
methodVisitor.visitLocalVariable("x3", "D", null, label0, label1, 7);
methodVisitor.visitLocalVariable("x4", "D", null, label0, label1, 9);
methodVisitor.visitLocalVariable("x5", "D", null, label0, label1, 11);
methodVisitor.visitLocalVariable("x6", "D", null, label0, label1, 13);
methodVisitor.visitLocalVariable("x7", "D", null, label0, label1, 15);
methodVisitor.visitLocalVariable("x8", "D", null, label0, label1, 17);
methodVisitor.visitLocalVariable("x9", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeColorMatrix$1;", null, label0, label1, 19);
methodVisitor.visitMaxs(19, 20);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
