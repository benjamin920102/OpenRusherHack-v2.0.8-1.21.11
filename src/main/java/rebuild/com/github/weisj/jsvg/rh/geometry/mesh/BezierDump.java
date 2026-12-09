package rebuild.com.github.weisj.jsvg.rh.geometry.mesh;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/geometry/mesh/Bezier.class
public final class BezierDump implements Opcodes {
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", null, "java/lang/Object", null);
classWriter.visitSource("Bezier.java", null);
classWriter.visitInnerClass("java/awt/geom/Point2D$Float", "java/awt/geom/Point2D", "Float", ACC_PUBLIC | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "a", "Ljava/awt/geom/Point2D$Float;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "b", "Ljava/awt/geom/Point2D$Float;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "c", "Ljava/awt/geom/Point2D$Float;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "d", "Ljava/awt/geom/Point2D$Float;", null, null);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", null, null);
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
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(42, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(43, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(44, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(45, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("a", "Ljava/awt/geom/Point2D$Float;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("b", "Ljava/awt/geom/Point2D$Float;", null, label0, label6, 2);
methodVisitor.visitLocalVariable("c", "Ljava/awt/geom/Point2D$Float;", null, label0, label6, 3);
methodVisitor.visitLocalVariable("d", "Ljava/awt/geom/Point2D$Float;", null, label0, label6, 4);
methodVisitor.visitMaxs(2, 5);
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
methodVisitor.visitLineNumber(48, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "curveTo", "(DDDDDD)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(49, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("p", "Ljava/awt/geom/Path2D;", null, label0, label2, 1);
methodVisitor.visitMaxs(13, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "inverse", "()Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, null);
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
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label1, 0);
methodVisitor.visitMaxs(6, 1);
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
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "midPoint", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(57, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "midPoint", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(58, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "midPoint", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(59, label3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "midPoint", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(60, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "midPoint", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(61, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "midPoint", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(62, label6);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/Split");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", false);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/Split", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("ab", "Ljava/awt/geom/Point2D$Float;", null, label1, label7, 1);
methodVisitor.visitLocalVariable("bc", "Ljava/awt/geom/Point2D$Float;", null, label2, label7, 2);
methodVisitor.visitLocalVariable("cd", "Ljava/awt/geom/Point2D$Float;", null, label3, label7, 3);
methodVisitor.visitLocalVariable("abbc", "Ljava/awt/geom/Point2D$Float;", null, label4, label7, 4);
methodVisitor.visitLocalVariable("bccd", "Ljava/awt/geom/Point2D$Float;", null, label5, label7, 5);
methodVisitor.visitLocalVariable("abbcbccd", "Ljava/awt/geom/Point2D$Float;", null, label6, label7, 6);
methodVisitor.visitMaxs(9, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "straightLine", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, null);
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
methodVisitor.visitLineNumber(68, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/LineBezier", "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("a", "Ljava/awt/geom/Point2D$Float;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("b", "Ljava/awt/geom/Point2D$Float;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "combine", "(Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;)Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, null);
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
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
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
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(72, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(FSUB);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(73, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/mesh/MeshUtil", "p", "(FF)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(FSUB);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(74, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/mesh/MeshUtil", "p", "(FF)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(FSUB);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(75, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/mesh/MeshUtil", "p", "(FF)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "x", "F");
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(FADD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitFieldInsn(GETFIELD, "java/awt/geom/Point2D$Float", "y", "F");
methodVisitor.visitInsn(FSUB);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(76, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/mesh/MeshUtil", "p", "(FF)Ljava/awt/geom/Point2D$Float;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "<init>", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(72, label5);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("b1", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("b2", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label6, 1);
methodVisitor.visitLocalVariable("b3", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label6, 2);
methodVisitor.visitMaxs(8, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "estimateStepCount", "(FF)I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(80, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(81, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "distanceSquared", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;FF)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "distanceSquared", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;FF)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(DD)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(82, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "distanceSquared", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;FF)D", false);
methodVisitor.visitLdcInsn(new Double("4.0"));
methodVisitor.visitInsn(DDIV);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitVarInsn(FLOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "distanceSquared", "(Ljava/awt/geom/Point2D$Float;Ljava/awt/geom/Point2D$Float;FF)D", false);
methodVisitor.visitLdcInsn(new Double("4.0"));
methodVisitor.visitInsn(DDIV);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(DD)D", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(80, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(DD)D", false);
methodVisitor.visitVarInsn(DSTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(83, label4);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitLdcInsn(new Double("18.0"));
methodVisitor.visitInsn(DMUL);
methodVisitor.visitVarInsn(DSTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(84, label5);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "max", "(DD)D", false);
methodVisitor.visitVarInsn(DSTORE, 3);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(85, label6);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "getExponent", "(D)I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(IDIV);
methodVisitor.visitInsn(IRETURN);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label7, 0);
methodVisitor.visitLocalVariable("scaleX", "F", null, label0, label7, 1);
methodVisitor.visitLocalVariable("scaleY", "F", null, label0, label7, 2);
methodVisitor.visitLocalVariable("steps", "D", null, label4, label7, 3);
methodVisitor.visitMaxs(8, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("Bezier{a=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "a", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", b=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "b", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", c=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "c", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", d=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/geometry/mesh/Bezier", "d", "Ljava/awt/geom/Point2D$Float;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitIntInsn(BIPUSH, 125);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(C)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/geometry/mesh/Bezier;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
