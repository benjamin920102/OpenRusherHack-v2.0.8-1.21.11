package rebuild.com.github.weisj.jsvg.rh.geometry.mesh;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/geometry/mesh/LineBezier.class
public final class LineBezierDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", null, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", null);

classWriter.visitSource("LineBezier.java", null);

classWriter.visitInnerClass("java/awt/geom/Point2D$Float", "java/awt/geom/Point2D", "Float", ACC_PUBLIC | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn(new Float("0.33333334"));
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FLjava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitLdcInsn(new Float("0.6666667"));
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FLjava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(37, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/LineBezier;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("a", "Ljava/awt/geom/Point2D$Float;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("b", "Ljava/awt/geom/Point2D$Float;", null, label0, label2, 2);
methodVisitor.visitMaxs(6, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "appendTo", "(Ljava/awt/geom/Path2D;)V", null, null);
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
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "lineTo", "(DD)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(42, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/LineBezier;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("p", "Ljava/awt/geom/Path2D;", null, label0, label2, 1);
methodVisitor.visitMaxs(5, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "split", "()Lcom/github/weisj/jsvg/rh/geometry/mesh/Split;", "()Lcom/github/weisj/jsvg/rh/geometry/mesh/Split<Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;>;", null);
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
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "midPoint", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(47, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/Split");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", false);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/Split", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/LineBezier;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("mid", "Ljava/awt/geom/Point2D$Float;", null, label1, label2, 1);
methodVisitor.visitMaxs(7, 2);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
