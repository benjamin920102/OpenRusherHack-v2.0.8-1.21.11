package rebuild.com.github.weisj.jsvg.rh.renderer.impl.context;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext.class
public final class PaintContextDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
new Part3(classWriter).emit();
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "Ljava/lang/Object;Lcom/github/weisj/jsvg/rh/nodes/prototype/Mutator<Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;>;", "java/lang/Object", new String[] { "com/github/weisj/jsvg/rh/nodes/prototype/Mutator" });
classWriter.visitSource("PaintContext.java", null);
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "color", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "fillPaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "strokePaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "opacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "fillOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "strokeOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "strokeContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "fillRule", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;Lcom/github/weisj/jsvg/rh/attributes/FillRule;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369426432, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369491968, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369557504, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369623040, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(9, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(6, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(7, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(8, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(63, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "color", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(64, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillPaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(65, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokePaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(66, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(67, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(68, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "opacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(69, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(71, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 8);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label9);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "isTrivial", "()Z", false);
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label10);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_FULL, 10, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/attributes/FillRule"}, 1, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"});
methodVisitor.visitInsn(ACONST_NULL);
Label label11 = new Label();
methodVisitor.visitJumpInsn(GOTO, label11);
methodVisitor.visitLabel(label10);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"});
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_FULL, 10, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/attributes/FillRule"}, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"});
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(72, label12);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillRule", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(73, label13);
methodVisitor.visitInsn(RETURN);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, label0, label14, 0);
methodVisitor.visitLocalVariable("color", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", null, label0, label14, 1);
methodVisitor.visitLocalVariable("fillPaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", null, label0, label14, 2);
methodVisitor.visitLocalVariable("fillOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", null, label0, label14, 3);
methodVisitor.visitLocalVariable("strokePaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", null, label0, label14, 4);
methodVisitor.visitLocalVariable("strokeOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", null, label0, label14, 5);
methodVisitor.visitLocalVariable("opacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", null, label0, label14, 6);
methodVisitor.visitLocalVariable("paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;", null, label0, label14, 7);
methodVisitor.visitLocalVariable("strokeContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, label0, label14, 8);
methodVisitor.visitLocalVariable("fillRule", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;", null, label0, label14, 9);
methodVisitor.visitMaxs(2, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "createDefault", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/paint/impl/PredefinedPaints", "DEFAULT_PAINT", "Lcom/github/weisj/jsvg/rh/paint/impl/AwtSVGPaint;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Percentage", "ONE", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/paint/impl/PredefinedPaints", "NONE", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Percentage", "ONE", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Percentage", "ONE", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder", "NORMAL", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(81, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "createDefault", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/FillRule", "Nonzero", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "<init>", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;Lcom/github/weisj/jsvg/rh/attributes/FillRule;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(76, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("currentColor", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", null, label0, label3, 0);
methodVisitor.visitMaxs(11, 1);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "parse", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(87, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "parseColorAttribute", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("fill");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Inherited", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Inherited;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Animatable", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Animatable;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(88, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getPaint", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/Inherited;Lcom/github/weisj/jsvg/rh/attributes/Animatable;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("fill-opacity");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Inherited", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Inherited;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Animatable", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Animatable;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(89, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getPercentage", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/Inherited;Lcom/github/weisj/jsvg/rh/attributes/Animatable;)Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("stroke");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Inherited", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Inherited;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Animatable", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Animatable;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(90, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getPaint", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/Inherited;Lcom/github/weisj/jsvg/rh/attributes/Animatable;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("stroke-opacity");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Inherited", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Inherited;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Animatable", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Animatable;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(91, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getPercentage", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/Inherited;Lcom/github/weisj/jsvg/rh/attributes/Animatable;)Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("opacity");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Percentage", "ONE", "Lcom/github/weisj/jsvg/rh/geometry/size/Percentage;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Inherited", "NO", "Lcom/github/weisj/jsvg/rh/attributes/Inherited;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Animatable", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Animatable;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(92, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getPercentage", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/Inherited;Lcom/github/weisj/jsvg/rh/attributes/Animatable;)Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(93, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/PaintOrder", "parse", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(94, label8);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "parse", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(95, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/FillRule", "parse", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/attributes/FillRule;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "<init>", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;Lcom/github/weisj/jsvg/rh/attributes/FillRule;)V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(86, label10);
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label11, 0);
methodVisitor.visitMaxs(12, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "parseColorAttribute", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(99, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("color");
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getColor", "(Ljava/lang/String;Ljava/awt/Color;)Ljava/awt/Color;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(100, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(101, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/awt/Color"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("color");
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/paint/impl/RGBColor");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/paint/impl/RGBColor", "<init>", "(Ljava/awt/Color;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getAnimatedColor", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/ColorValue;)Lcom/github/weisj/jsvg/rh/animation/value/AnimatedColor;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(102, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(103, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/animation/value/AnimatedColor"}, 0, null);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/paint/impl/AwtSVGPaint");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/paint/impl/AwtSVGPaint", "<init>", "(Ljava/awt/Paint;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("c", "Ljava/awt/Color;", null, label1, label5, 1);
methodVisitor.visitLocalVariable("animatedColor", "Lcom/github/weisj/jsvg/rh/animation/value/AnimatedColor;", null, label3, label5, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
}
}
private static final class Part2 implements Opcodes {
final ClassWriter classWriter;
Part2(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "derive", "(Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(107, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "color", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "color", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(108, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/paint/SVGPaint", "derive", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", true);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillPaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillPaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(109, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/paint/SVGPaint", "derive", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(110, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 4, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 5, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokePaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokePaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(111, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/paint/SVGPaint", "derive", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", true);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(112, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label8);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
Label label9 = new Label();
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 6, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 7, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "opacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "opacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(113, label10);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "multiply", "(Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;)Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;", true);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(114, label11);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;");
Label label12 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label12);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;");
Label label13 = new Label();
methodVisitor.visitJumpInsn(GOTO, label13);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 8, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;");
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(115, label13);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 9, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/PaintOrder"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;");
Label label14 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label14);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(116, label15);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "derive", "(Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", false);
Label label16 = new Label();
methodVisitor.visitJumpInsn(GOTO, label16);
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(117, label14);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 9, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/PaintOrder"});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;");
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(118, label16);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 10, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillRule", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;");
Label label17 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label17);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillRule", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/FillRule", "Inherit", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;");
methodVisitor.visitJumpInsn(IF_ACMPEQ, label17);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(119, label18);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillRule", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;");
Label label19 = new Label();
methodVisitor.visitJumpInsn(GOTO, label19);
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(120, label17);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 10, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillRule", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;");
methodVisitor.visitLabel(label19);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext"}, 11, new Object[] {label0, label0, "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/paint/SVGPaint", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/value/PercentageValue", "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/attributes/FillRule"});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "<init>", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/paint/SVGPaint;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;Lcom/github/weisj/jsvg/rh/attributes/FillRule;)V", false);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(107, label20);
methodVisitor.visitInsn(ARETURN);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, label0, label21, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, label0, label21, 1);
methodVisitor.visitMaxs(12, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "mutate", "(Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(125, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "derive", "(Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("element", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
}
}
private static final class Part3 implements Opcodes {
final ClassWriter classWriter;
Part3(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(130, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("PaintContext{color=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "color", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", fillPaint=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillPaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", strokePaint=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokePaint", "Lcom/github/weisj/jsvg/rh/paint/SVGPaint;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", opacity=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "opacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", fillOpacity=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", strokeOpacity=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeOpacity", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageValue;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", strokeContext=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "strokeContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", paintOrder=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", fillRule=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "fillRule", "Lcom/github/weisj/jsvg/rh/attributes/FillRule;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitIntInsn(BIPUSH, 125);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(C)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "mutate", "(Ljava/lang/Object;)Ljava/lang/Object;", null, null);
methodVisitor.visitParameter(null, 4096);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(44, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/context/PaintContext", "mutate", "(Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/PaintContext;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
