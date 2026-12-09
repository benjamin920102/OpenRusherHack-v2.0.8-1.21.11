package rebuild.com.github.weisj.jsvg.rh.attributes.transform;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/transform/TransformPart.class
public final class TransformPartDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
new Part3(classWriter).emit();
new Part4(classWriter).emit();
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", null, "java/lang/Object", null);
classWriter.visitSource("TransformPart.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "TransformType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "IDENTITY_MATRIX", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "IDENTITY_TRANSLATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "IDENTITY_SCALE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "IDENTITY_ROTATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "IDENTITY_SKEW", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "type", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;[Lcom/github/weisj/jsvg/rh/geometry/size/Length;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, TypePath.fromString("["), "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(100, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(101, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "type", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(102, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(103, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("type", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, label0, label4, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "identityOfType", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;)Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, null);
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
methodVisitor.visitLineNumber(106, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "ordinal", "()I", false);
Label label1 = new Label();
Label label2 = new Label();
Label label3 = new Label();
Label label4 = new Label();
Label label5 = new Label();
Label label6 = new Label();
methodVisitor.visitTableSwitchInsn(0, 10, label6, new Label[] { label1, label2, label2, label2, label3, label3, label3, label4, label5, label5, label5 });
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(108, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_MATRIX", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(112, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_TRANSLATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(116, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_SCALE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(118, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_ROTATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(122, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_SKEW", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(124, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalArgumentException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("Unknown transform type: ");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalArgumentException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLocalVariable("type", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, label0, label7, 0);
methodVisitor.visitMaxs(4, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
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
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(130, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPLE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(FRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(131, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitInsn(FRETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("part", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("index", "I", null, label0, label2, 1);
methodVisitor.visitLocalVariable("fallback", "F", null, label0, label2, 2);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label2, 3);
methodVisitor.visitMaxs(2, 4);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "interpolate", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;F)Ljava/awt/geom/AffineTransform;", null, null);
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
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "type", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "interpolationType", "()Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(137, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "type", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "interpolationType", "()Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(138, label2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(139, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "toTransform", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "toTransform", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "interpolate", "(Ljava/awt/geom/AffineTransform;Ljava/awt/geom/AffineTransform;F)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(141, label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "ordinal", "()I", false);
Label label5 = new Label();
Label label6 = new Label();
Label label7 = new Label();
Label label8 = new Label();
Label label9 = new Label();
Label label10 = new Label();
methodVisitor.visitTableSwitchInsn(0, 10, label10, new Label[] { label5, label6, label6, label6, label7, label7, label7, label8, label9, label9, label9 });
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(143, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "toTransform", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "toTransform", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "interpolate", "(Ljava/awt/geom/AffineTransform;Ljava/awt/geom/AffineTransform;F)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(147, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(149, label11);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(150, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(148, label13);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(152, label14);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(153, label15);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(151, label16);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(147, label17);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/awt/geom/AffineTransform", "getTranslateInstance", "(DD)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(157, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(158, label18);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(FSTORE, 7);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(159, label19);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(FSTORE, 8);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(160, label20);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(FLOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(FSTORE, 9);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(161, label21);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 8);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(162, label22);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitVarInsn(FLOAD, 9);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(163, label23);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(161, label24);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/awt/geom/AffineTransform", "getScaleInstance", "(DD)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(165, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(167, label25);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(168, label26);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(166, label27);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(170, label28);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(171, label29);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(169, label30);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(173, label31);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(174, label32);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(172, label33);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
Label label34 = new Label();
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(165, label34);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/awt/geom/AffineTransform", "getRotateInstance", "(DDD)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(178, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(181, label35);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(182, label36);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(180, label37);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(179, label38);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "tan", "(D)D", false);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(185, label39);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(186, label40);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "getEntry", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;IFLcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(184, label41);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "lerp", "(FFF)F", false);
methodVisitor.visitInsn(F2D);
Label label42 = new Label();
methodVisitor.visitLabel(label42);
methodVisitor.visitLineNumber(183, label42);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "tan", "(D)D", false);
Label label43 = new Label();
methodVisitor.visitLabel(label43);
methodVisitor.visitLineNumber(178, label43);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/awt/geom/AffineTransform", "getShearInstance", "(DD)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(188, label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalStateException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalStateException", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
Label label44 = new Label();
methodVisitor.visitLabel(label44);
methodVisitor.visitLocalVariable("aScaleX", "F", null, label18, label8, 6);
methodVisitor.visitLocalVariable("aScaleY", "F", null, label19, label8, 7);
methodVisitor.visitLocalVariable("bScaleX", "F", null, label20, label8, 8);
methodVisitor.visitLocalVariable("bScaleY", "F", null, label21, label8, 9);
methodVisitor.visitLocalVariable("a", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label44, 0);
methodVisitor.visitLocalVariable("b", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label44, 1);
methodVisitor.visitLocalVariable("measureContext", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label44, 2);
methodVisitor.visitLocalVariable("t", "F", null, label0, label44, 3);
methodVisitor.visitLocalVariable("aType", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, label1, label44, 4);
methodVisitor.visitLocalVariable("bType", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, label2, label44, 5);
methodVisitor.visitMaxs(10, 10);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "canBeFlattened", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(193, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitVarInsn(ASTORE, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(194, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "isAbsolute", "()Z", false);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNE, label4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(193, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(3, 1);
methodVisitor.visitJumpInsn(GOTO, label1);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(196, label2);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("value", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, label3, label4, 4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label5, 0);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toTransform", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/AffineTransform;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Contract;", false);
annotationVisitor0.visit("value", "_ -> new");
annotationVisitor0.visit("pure", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitLineNumber(201, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/AffineTransform");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/AffineTransform", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "applyToTransform", "(Ljava/awt/geom/AffineTransform;Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("measureContext", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "applyToTransform", "(Ljava/awt/geom/AffineTransform;Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/AffineTransform;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Contract;", false);
annotationVisitor0.visit("value", "_,_ -> param1");
annotationVisitor0.visit("pure", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitLineNumber(207, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "applyToTransform", "(Ljava/awt/geom/AffineTransform;Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;F)Ljava/awt/geom/AffineTransform;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("transform", "Ljava/awt/geom/AffineTransform;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("measureContext", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "applyToTransform", "(Ljava/awt/geom/AffineTransform;Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;F)Ljava/awt/geom/AffineTransform;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Contract;", false);
annotationVisitor0.visit("value", "_,_,_ -> param1");
annotationVisitor0.visit("pure", Boolean.TRUE);
annotationVisitor0.visitEnd();
}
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
methodVisitor.visitAnnotableParameterCount(3, false);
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
methodVisitor.visitLineNumber(214, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "type", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "ordinal", "()I", false);
Label label1 = new Label();
Label label2 = new Label();
Label label3 = new Label();
Label label4 = new Label();
Label label5 = new Label();
Label label6 = new Label();
Label label7 = new Label();
Label label8 = new Label();
Label label9 = new Label();
Label label10 = new Label();
Label label11 = new Label();
Label label12 = new Label();
methodVisitor.visitTableSwitchInsn(0, 10, label12, new Label[] { label1, label2, label3, label4, label5, label6, label7, label8, label9, label10, label11 });
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(216, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/AffineTransform");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(217, label13);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(218, label14);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(219, label15);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(220, label16);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(221, label17);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(222, label18);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/AffineTransform", "<init>", "(FFFFFF)V", false);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(216, label19);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "concatenate", "(Ljava/awt/geom/AffineTransform;)V", false);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(223, label20);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(225, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(226, label21);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(227, label22);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(F2D);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(225, label23);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "translate", "(DD)V", false);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(228, label24);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(230, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "translate", "(DD)V", false);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(231, label25);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(233, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "translate", "(DD)V", false);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(234, label26);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(236, label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitInsn(ICONST_1);
Label label27 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label27);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(237, label28);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(FSTORE, 4);
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(238, label29);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "scale", "(DD)V", false);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(239, label30);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(240, label27);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "scale", "(DD)V", false);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(242, label31);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(244, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "scale", "(DD)V", false);
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(245, label32);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(247, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(DCONST_1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "scale", "(DD)V", false);
Label label33 = new Label();
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(248, label33);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(250, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitInsn(ICONST_1);
Label label34 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label34);
Label label35 = new Label();
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(251, label35);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "rotate", "(D)V", false);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(253, label34);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label36 = new Label();
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(254, label36);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label37 = new Label();
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(255, label37);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(253, label38);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "rotate", "(DDD)V", false);
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(257, label39);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(259, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitInsn(ICONST_1);
Label label40 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label40);
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(260, label41);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "tan", "(D)D", false);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "shear", "(DD)V", false);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(262, label40);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "tan", "(D)D", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label42 = new Label();
methodVisitor.visitLabel(label42);
methodVisitor.visitLineNumber(263, label42);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "tan", "(D)D", false);
Label label43 = new Label();
methodVisitor.visitLabel(label43);
methodVisitor.visitLineNumber(262, label43);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "shear", "(DD)V", false);
Label label44 = new Label();
methodVisitor.visitLabel(label44);
methodVisitor.visitLineNumber(265, label44);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(267, label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "tan", "(D)D", false);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "shear", "(DD)V", false);
Label label45 = new Label();
methodVisitor.visitLabel(label45);
methodVisitor.visitLineNumber(268, label45);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(270, label11);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "toRadians", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Math", "tan", "(D)D", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/AffineTransform", "shear", "(DD)V", false);
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(273, label12);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARETURN);
Label label46 = new Label();
methodVisitor.visitLabel(label46);
methodVisitor.visitLocalVariable("scale", "F", null, label29, label30, 4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label46, 0);
methodVisitor.visitLocalVariable("transform", "Ljava/awt/geom/AffineTransform;", null, label0, label46, 1);
methodVisitor.visitLocalVariable("measureContext", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label46, 2);
methodVisitor.visitLocalVariable("progress", "F", null, label0, label46, 3);
methodVisitor.visitMaxs(10, 5);
methodVisitor.visitEnd();
}
}
}
private static final class Part4 implements Opcodes {
final ClassWriter classWriter;
Part4(ClassWriter classWriter){this.classWriter=classWriter;}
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
methodVisitor.visitLineNumber(278, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("TransformPart{type=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "type", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", values=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "values", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(280, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Arrays", "toString", "([Ljava/lang/Object;)Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitIntInsn(BIPUSH, 125);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(C)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(278, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;", null, label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "MATRIX", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/geometry/size/Length");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ONE", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ONE", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;[Lcom/github/weisj/jsvg/rh/geometry/size/Length;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_MATRIX", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(86, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "TRANSLATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/geometry/size/Length");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;[Lcom/github/weisj/jsvg/rh/geometry/size/Length;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_TRANSLATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(88, label2);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SCALE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/geometry/size/Length");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ONE", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ONE", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;[Lcom/github/weisj/jsvg/rh/geometry/size/Length;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_SCALE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(91, label3);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "ROTATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/geometry/size/Length");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;[Lcom/github/weisj/jsvg/rh/geometry/size/Length;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_ROTATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(94, label4);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "ROTATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/geometry/size/Length");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;[Lcom/github/weisj/jsvg/rh/geometry/size/Length;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "IDENTITY_SKEW", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(7, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
