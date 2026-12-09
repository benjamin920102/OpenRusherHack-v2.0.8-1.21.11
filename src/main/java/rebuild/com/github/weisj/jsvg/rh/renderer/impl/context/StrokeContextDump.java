package rebuild.com.github.weisj.jsvg.rh.renderer.impl.context;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext.class
public final class StrokeContextDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", null, "java/lang/Object", null);
classWriter.visitSource("StrokeContext.java", null);
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "lineCap", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "lineJoin", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "miterLimit", "F", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "dashPattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL, "dashOffset", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", null, null);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;F[Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;)V", null, null);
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
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369426432, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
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
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(51, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(52, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineCap", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(53, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineJoin", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(54, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "miterLimit", "F");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(55, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "validateDashPattern", "([Lcom/github/weisj/jsvg/rh/geometry/size/Length;)[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashPattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(56, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashOffset", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(57, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("lineCap", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;", null, label0, label8, 2);
methodVisitor.visitLocalVariable("lineJoin", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;", null, label0, label8, 3);
methodVisitor.visitLocalVariable("miterLimit", "F", null, label0, label8, 4);
methodVisitor.visitLocalVariable("dashPattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, label0, label8, 5);
methodVisitor.visitLocalVariable("dashOffset", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", null, label0, label8, 6);
methodVisitor.visitMaxs(2, 7);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "validateDashPattern", "([Lcom/github/weisj/jsvg/rh/geometry/size/Length;)[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/Contract;", false);
annotationVisitor0.visit("value", "null -> null");
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(62, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARRAYLENGTH);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(63, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ASTORE, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(64, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "raw", "()F", false);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCMPG);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFGE, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(66, label7);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/geometry/size/Length");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(68, label6);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/geometry/size/Length"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "isZero", "()Z", false);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFNE, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(63, label8);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitIincInsn(3, 1);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(71, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/geometry/size/Length");
methodVisitor.visitInsn(ARETURN);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLocalVariable("length", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, label5, label8, 4);
methodVisitor.visitLocalVariable("pattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", null, label0, label9, 0);
methodVisitor.visitMaxs(2, 5);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "derive", "(Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(76, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "isTrivial", "()Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(77, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(78, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "derive", "(Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;)Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(79, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineCap", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;");
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineCap", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 3, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineCap", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;");
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(80, label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 4, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap"});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineJoin", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;");
Label label7 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineJoin", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;");
Label label8 = new Label();
methodVisitor.visitJumpInsn(GOTO, label8);
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 4, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineJoin", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;");
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(81, label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 5, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap", "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin"});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "miterLimit", "F");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "isSpecified", "(F)Z", false);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "miterLimit", "F");
Label label10 = new Label();
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 5, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap", "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "miterLimit", "F");
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(82, label10);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 6, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap", "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin", Opcodes.FLOAT});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashPattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label11);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashPattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label12 = new Label();
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 6, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap", "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin", Opcodes.FLOAT});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashPattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(83, label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 7, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap", "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin", Opcodes.FLOAT, "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;"});
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashOffset", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label13);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashOffset", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
Label label14 = new Label();
methodVisitor.visitJumpInsn(GOTO, label14);
methodVisitor.visitLabel(label13);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 7, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap", "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin", Opcodes.FLOAT, "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;"});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashOffset", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
methodVisitor.visitLabel(label14);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext"}, 8, new Object[] {label2, label2, "com/github/weisj/jsvg/rh/attributes/value/LengthValue", "com/github/weisj/jsvg/rh/attributes/stroke/LineCap", "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin", Opcodes.FLOAT, "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", "com/github/weisj/jsvg/rh/attributes/value/LengthValue"});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;F[Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;)V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(77, label15);
methodVisitor.visitInsn(ARETURN);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, label0, label16, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, label0, label16, 1);
methodVisitor.visitMaxs(8, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isTrivial", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(87, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineCap", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;");
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineJoin", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;");
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "miterLimit", "F");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(90, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "isUnspecified", "(F)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashPattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashOffset", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitInsn(ICONST_1);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(87, label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, label0, label4, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "createDefault", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, null);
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
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "RAW", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/stroke/LineCap", "Butt", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin", "Miter", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;");
methodVisitor.visitLdcInsn(new Float("4.0"));
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/geometry/size/Length");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Length", "ZERO", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;F[Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(8, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "parse", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, null);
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
methodVisitor.visitLineNumber(100, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("stroke-width");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "LENGTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Inherited", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Inherited;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Animatable", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Animatable;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(101, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/attributes/Inherited;Lcom/github/weisj/jsvg/rh/attributes/Animatable;)Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("stroke-linecap");
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;"));
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(102, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnumNullable", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/stroke/LineCap");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("stroke-linejoin");
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;"));
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(103, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getEnumNullable", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/stroke/LineJoin");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("stroke-miterlimit");
methodVisitor.visitLdcInsn(new Float("NaN"));
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(104, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getNonNegativeFloat", "(Ljava/lang/String;F)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("stroke-dasharray");
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "LENGTH", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(105, label5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLengthList", "(Ljava/lang/String;[Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;)[Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitLdcInsn("stroke-dashoffset");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/value/PercentageDimension", "CUSTOM", "Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Inherited", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Inherited;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Animatable", "YES", "Lcom/github/weisj/jsvg/rh/attributes/Animatable;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(106, label6);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "getLength", "(Ljava/lang/String;Lcom/github/weisj/jsvg/rh/attributes/value/PercentageDimension;Lcom/github/weisj/jsvg/rh/attributes/Inherited;Lcom/github/weisj/jsvg/rh/attributes/Animatable;)Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "<init>", "(Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;F[Lcom/github/weisj/jsvg/rh/geometry/size/Length;Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(100, label7);
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label8, 0);
methodVisitor.visitMaxs(12, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(112, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("StrokeContext{strokeWidth=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "strokeWidth", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", lineCap=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineCap", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineCap;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", lineJoin=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "lineJoin", "Lcom/github/weisj/jsvg/rh/attributes/stroke/LineJoin;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", miterLimit=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "miterLimit", "F");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(F)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", dashPattern=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashPattern", "[Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(117, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Arrays", "toString", "([Ljava/lang/Object;)Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", dashOffset=");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext", "dashOffset", "Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitIntInsn(BIPUSH, 125);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(C)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(112, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/context/StrokeContext;", null, label0, label3, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
