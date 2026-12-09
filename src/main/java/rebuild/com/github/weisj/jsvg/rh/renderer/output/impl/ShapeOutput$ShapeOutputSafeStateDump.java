package rebuild.com.github.weisj.jsvg.rh.renderer.output.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState.class
public final class ShapeOutput$ShapeOutputSafeStateDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", null, "java/lang/Object", new String[] { "com/github/weisj/jsvg/rh/renderer/output/Output$SafeState" });

classWriter.visitSource("ShapeOutput.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput", "ShapeOutputSafeState", ACC_PRIVATE | ACC_STATIC);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", "com/github/weisj/jsvg/rh/renderer/output/Output", "SafeState", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "shapeOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "oldStroke", "Ljava/awt/Stroke;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "oldTransform", "Ljava/awt/geom/AffineTransform;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "oldClip", "Ljava/awt/geom/Area;", null, null);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;)V", null, null);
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
methodVisitor.visitLineNumber(252, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(253, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "shapeOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(254, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput", "stroke", "()Ljava/awt/Stroke;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "oldStroke", "Ljava/awt/Stroke;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(255, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput", "transform", "()Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "oldTransform", "Ljava/awt/geom/AffineTransform;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(256, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput", "access$100", "(Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;)Ljava/awt/Shape;", false);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label5);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Area");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput", "access$100", "(Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;)Ljava/awt/Shape;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Area", "<init>", "(Ljava/awt/Shape;)V", false);
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput"}, 1, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState"});
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput"}, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "java/awt/geom/Area"});
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "oldClip", "Ljava/awt/geom/Area;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(257, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("shapeOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;", null, label0, label8, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "restore", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(261, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "shapeOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "oldStroke", "Ljava/awt/Stroke;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput", "access$202", "(Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;Ljava/awt/Stroke;)Ljava/awt/Stroke;", false);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(262, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "shapeOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "oldTransform", "Ljava/awt/geom/AffineTransform;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput", "access$302", "(Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;Ljava/awt/geom/AffineTransform;)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(POP);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(263, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "shapeOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "oldClip", "Ljava/awt/geom/Area;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput", "access$102", "(Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;Ljava/awt/Shape;)Ljava/awt/Shape;", false);
methodVisitor.visitInsn(POP);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(264, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState;", null, label0, label4, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_SYNTHETIC, "<init>", "(Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$1;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(246, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState", "<init>", "(Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$ShapeOutputSafeState;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("x1", "Lcom/github/weisj/jsvg/rh/renderer/output/impl/ShapeOutput$1;", null, label0, label1, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
