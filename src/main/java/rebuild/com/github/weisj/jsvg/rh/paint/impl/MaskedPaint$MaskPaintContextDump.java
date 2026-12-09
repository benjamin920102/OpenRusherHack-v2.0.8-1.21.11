package rebuild.com.github.weisj.jsvg.rh.paint.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext.class
public final class MaskedPaint$MaskPaintContextDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", null, "java/lang/Object", new String[] { "java/awt/PaintContext" });
classWriter.visitSource("MaskedPaint.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint", "MaskPaintContext", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "parentContext", "Ljava/awt/PaintContext;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "colorModel", "Ljava/awt/image/ColorModel;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "numColorComponents", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "parentColorModel", "Ljava/awt/image/ColorModel;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "maskRaster", "Ljava/awt/image/Raster;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "offset", "Ljava/awt/Point;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "maskBand", "I", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Ljava/awt/PaintContext;Ljava/awt/image/Raster;Ljava/awt/Point;Lcom/github/weisj/jsvg/rh/attributes/MaskType;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(95, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(96, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentContext", "Ljava/awt/PaintContext;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(97, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/PaintContext", "getColorModel", "()Ljava/awt/image/ColorModel;", true);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentColorModel", "Ljava/awt/image/ColorModel;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(98, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "maskRaster", "Ljava/awt/image/Raster;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(99, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "offset", "Ljava/awt/Point;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(100, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/PaintContext", "getColorModel", "()Ljava/awt/image/ColorModel;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "hasAlpha", "()Z", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(101, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentColorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "colorModel", "Ljava/awt/image/ColorModel;");
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(103, label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "java/awt/PaintContext", "java/awt/image/Raster", "java/awt/Point", "com/github/weisj/jsvg/rh/attributes/MaskType"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "java/awt/image/ComponentColorModel");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/PaintContext", "getColorModel", "()Ljava/awt/image/ColorModel;", true);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(104, label9);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "getColorSpace", "()Ljava/awt/color/ColorSpace;", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/ComponentColorModel", "<init>", "(Ljava/awt/color/ColorSpace;ZZII)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "colorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(106, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "colorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "getNumColorComponents", "()I", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "numColorComponents", "I");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(107, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/MaskType", "Alpha", "Lcom/github/weisj/jsvg/rh/attributes/MaskType;");
Label label11 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label11);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "getNumBands", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
Label label12 = new Label();
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 5, new Object[] {"com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "java/awt/PaintContext", "java/awt/image/Raster", "java/awt/Point", "com/github/weisj/jsvg/rh/attributes/MaskType"}, 2, new Object[] {"com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", Opcodes.INTEGER});
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "maskBand", "I");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(108, label13);
methodVisitor.visitInsn(RETURN);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext;", null, label0, label14, 0);
methodVisitor.visitLocalVariable("parentContext", "Ljava/awt/PaintContext;", null, label0, label14, 1);
methodVisitor.visitLocalVariable("maskRaster", "Ljava/awt/image/Raster;", null, label0, label14, 2);
methodVisitor.visitLocalVariable("offset", "Ljava/awt/Point;", null, label0, label14, 3);
methodVisitor.visitLocalVariable("maskType", "Lcom/github/weisj/jsvg/rh/attributes/MaskType;", null, label0, label14, 4);
methodVisitor.visitMaxs(8, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getColorModel", "()Ljava/awt/image/ColorModel;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(112, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "colorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "dispose", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(117, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentContext", "Ljava/awt/PaintContext;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/PaintContext", "dispose", "()V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(118, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getRaster", "(IIII)Ljava/awt/image/Raster;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(122, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentContext", "Ljava/awt/PaintContext;");
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/PaintContext", "getRaster", "(IIII)Ljava/awt/image/Raster;", true);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(124, label1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "getMinX", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 6);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(125, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "getMinY", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 7);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(128, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(INSTANCEOF, "java/awt/image/WritableRaster");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(129, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentColorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "colorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "equals", "(Ljava/lang/Object;)Z", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(130, label7);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "createCompatibleWritableRaster", "()Ljava/awt/image/WritableRaster;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(131, label8);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ILOAD, 6);
methodVisitor.visitInsn(INEG);
methodVisitor.visitVarInsn(ILOAD, 7);
methodVisitor.visitInsn(INEG);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/WritableRaster", "setDataElements", "(IILjava/awt/image/Raster;)V", false);
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(133, label6);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"java/awt/image/Raster", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/awt/image/BufferedImage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentColorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitTypeInsn(CHECKCAST, "java/awt/image/WritableRaster");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentColorModel", "Ljava/awt/image/ColorModel;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(135, label10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "isAlphaPremultiplied", "()Z", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/BufferedImage", "<init>", "(Ljava/awt/image/ColorModel;Ljava/awt/image/WritableRaster;ZLjava/util/Hashtable;)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(136, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "colorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(137, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "createCompatibleSampleModel", "(II)Ljava/awt/image/SampleModel;", false);
methodVisitor.visitTypeInsn(NEW, "java/awt/Point");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/Point", "<init>", "(II)V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(136, label13);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/awt/image/Raster", "createWritableRaster", "(Ljava/awt/image/SampleModel;Ljava/awt/Point;)Ljava/awt/image/WritableRaster;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(138, label14);
methodVisitor.visitTypeInsn(NEW, "java/awt/image/BufferedImage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "colorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/BufferedImage", "<init>", "(Ljava/awt/image/ColorModel;Ljava/awt/image/WritableRaster;ZLjava/util/Hashtable;)V", false);
methodVisitor.visitVarInsn(ASTORE, 10);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(139, label15);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "getGraphics", "()Ljava/awt/Graphics;", false);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(140, label16);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics", "drawImage", "(Ljava/awt/Image;IILjava/awt/image/ImageObserver;)Z", false);
methodVisitor.visitInsn(POP);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(141, label17);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics", "dispose", "()V", false);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(142, label18);
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(144, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(145, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "getColorModel", "()Ljava/awt/image/ColorModel;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "getNumComponents", "()I", false);
methodVisitor.visitTypeInsn(NEW, "java/awt/Point");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/Point", "<init>", "(II)V", false);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(144, label20);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/awt/image/Raster", "createInterleavedRaster", "(IIIILjava/awt/Point;)Ljava/awt/image/WritableRaster;", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(146, label21);
methodVisitor.visitTypeInsn(NEW, "java/awt/image/ColorConvertOp");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "parentColorModel", "Ljava/awt/image/ColorModel;");
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(147, label22);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "getColorSpace", "()Ljava/awt/color/ColorSpace;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "colorModel", "Ljava/awt/image/ColorModel;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "getColorSpace", "()Ljava/awt/color/ColorSpace;", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/ColorConvertOp", "<init>", "(Ljava/awt/color/ColorSpace;Ljava/awt/color/ColorSpace;Ljava/awt/RenderingHints;)V", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(148, label23);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorConvertOp", "filter", "(Ljava/awt/image/Raster;Ljava/awt/image/WritableRaster;)Ljava/awt/image/WritableRaster;", false);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(151, label9);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/awt/image/WritableRaster"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "maskRaster", "Ljava/awt/image/Raster;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "getMinX", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 9);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(152, label24);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "maskRaster", "Ljava/awt/image/Raster;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "getMinY", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 10);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(153, label25);
methodVisitor.visitVarInsn(ILOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "maskRaster", "Ljava/awt/image/Raster;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "getWidth", "()I", false);
methodVisitor.visitInsn(IADD);
methodVisitor.visitVarInsn(ISTORE, 11);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(154, label26);
methodVisitor.visitVarInsn(ILOAD, 10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "maskRaster", "Ljava/awt/image/Raster;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "getHeight", "()I", false);
methodVisitor.visitInsn(IADD);
methodVisitor.visitVarInsn(ISTORE, 12);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(156, label27);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 13);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitFrame(Opcodes.F_FULL, 14, new Object[] {"com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, "java/awt/image/Raster", Opcodes.INTEGER, Opcodes.INTEGER, "java/awt/image/WritableRaster", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 13);
methodVisitor.visitVarInsn(ILOAD, 4);
Label label29 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label29);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(157, label30);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 14);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 14);
methodVisitor.visitVarInsn(ILOAD, 3);
Label label32 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label32);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(158, label33);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 14);
methodVisitor.visitInsn(IADD);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "offset", "Ljava/awt/Point;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/Point", "x", "I");
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ISTORE, 15);
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(159, label34);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 13);
methodVisitor.visitInsn(IADD);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "offset", "Ljava/awt/Point;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/Point", "y", "I");
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ISTORE, 16);
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(162, label35);
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitVarInsn(ILOAD, 9);
Label label36 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPLT, label36);
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitVarInsn(ILOAD, 11);
methodVisitor.visitJumpInsn(IF_ICMPGE, label36);
methodVisitor.visitVarInsn(ILOAD, 16);
methodVisitor.visitVarInsn(ILOAD, 10);
methodVisitor.visitJumpInsn(IF_ICMPLT, label36);
methodVisitor.visitVarInsn(ILOAD, 16);
methodVisitor.visitVarInsn(ILOAD, 12);
methodVisitor.visitJumpInsn(IF_ICMPGE, label36);
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(163, label37);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "maskRaster", "Ljava/awt/image/Raster;");
methodVisitor.visitVarInsn(ILOAD, 15);
methodVisitor.visitVarInsn(ILOAD, 16);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "maskBand", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/Raster", "getSample", "(III)I", false);
methodVisitor.visitVarInsn(ISTORE, 17);
Label label38 = new Label();
methodVisitor.visitLabel(label38);
Label label39 = new Label();
methodVisitor.visitJumpInsn(GOTO, label39);
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(165, label36);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 17);
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(167, label39);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 17);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ILOAD, 14);
methodVisitor.visitVarInsn(ILOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "numColorComponents", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/WritableRaster", "getSample", "(III)I", false);
methodVisitor.visitInsn(IMUL);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ColorUtil", "div255", "(I)I", false);
methodVisitor.visitVarInsn(ISTORE, 18);
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(168, label40);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ILOAD, 14);
methodVisitor.visitVarInsn(ILOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", "numColorComponents", "I");
methodVisitor.visitVarInsn(ILOAD, 18);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/WritableRaster", "setSample", "(IIII)V", false);
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(157, label41);
methodVisitor.visitIincInsn(14, 1);
methodVisitor.visitJumpInsn(GOTO, label31);
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(156, label32);
methodVisitor.visitFrame(Opcodes.F_FULL, 14, new Object[] {"com/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, "java/awt/image/Raster", Opcodes.INTEGER, Opcodes.INTEGER, "java/awt/image/WritableRaster", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitIincInsn(13, 1);
methodVisitor.visitJumpInsn(GOTO, label28);
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(172, label29);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitInsn(ARETURN);
Label label42 = new Label();
methodVisitor.visitLabel(label42);
methodVisitor.visitLocalVariable("result", "Ljava/awt/image/WritableRaster;", null, label8, label6, 8);
methodVisitor.visitLocalVariable("parentImage", "Ljava/awt/image/BufferedImage;", null, label11, label18, 9);
methodVisitor.visitLocalVariable("resultImage", "Ljava/awt/image/BufferedImage;", null, label15, label18, 10);
methodVisitor.visitLocalVariable("graphics", "Ljava/awt/Graphics;", null, label16, label18, 11);
methodVisitor.visitLocalVariable("result", "Ljava/awt/image/WritableRaster;", null, label14, label4, 8);
methodVisitor.visitLocalVariable("colorConvertOp", "Ljava/awt/image/ColorConvertOp;", null, label23, label9, 9);
methodVisitor.visitLocalVariable("luminance", "I", null, label38, label36, 17);
methodVisitor.visitLocalVariable("rx", "I", null, label34, label41, 15);
methodVisitor.visitLocalVariable("ry", "I", null, label35, label41, 16);
methodVisitor.visitLocalVariable("luminance", "I", null, label39, label41, 17);
methodVisitor.visitLocalVariable("newAlpha", "I", null, label40, label41, 18);
methodVisitor.visitLocalVariable("i", "I", null, label31, label32, 14);
methodVisitor.visitLocalVariable("j", "I", null, label28, label29, 13);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/paint/impl/MaskedPaint$MaskPaintContext;", null, label0, label42, 0);
methodVisitor.visitLocalVariable("x", "I", null, label0, label42, 1);
methodVisitor.visitLocalVariable("y", "I", null, label0, label42, 2);
methodVisitor.visitLocalVariable("w", "I", null, label0, label42, 3);
methodVisitor.visitLocalVariable("h", "I", null, label0, label42, 4);
methodVisitor.visitLocalVariable("parentRaster", "Ljava/awt/image/Raster;", null, label1, label42, 5);
methodVisitor.visitLocalVariable("parentMinX", "I", null, label2, label42, 6);
methodVisitor.visitLocalVariable("parentMinY", "I", null, label3, label42, 7);
methodVisitor.visitLocalVariable("result", "Ljava/awt/image/WritableRaster;", null, label21, label42, 8);
methodVisitor.visitLocalVariable("softMaskMinX", "I", null, label24, label42, 9);
methodVisitor.visitLocalVariable("softMaskMinY", "I", null, label25, label42, 10);
methodVisitor.visitLocalVariable("softMaskMaxX", "I", null, label26, label42, 11);
methodVisitor.visitLocalVariable("softMaskMaxY", "I", null, label27, label42, 12);
methodVisitor.visitMaxs(8, 19);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
