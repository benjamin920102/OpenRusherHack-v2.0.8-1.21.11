package rebuild.com.github.weisj.jsvg.rh.attributes.transform;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType.class
public final class TransformPart$TransformTypeDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "Ljava/lang/Enum<Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;>;Lcom/github/weisj/jsvg/rh/attributes/HasMatchName;", "java/lang/Enum", new String[] { "com/github/weisj/jsvg/rh/attributes/HasMatchName" });

classWriter.visitSource("TransformPart.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "com/github/weisj/jsvg/rh/attributes/transform/TransformPart", "TransformType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "MATRIX", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "TRANSLATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "TRANSLATE_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "TRANSLATE_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SCALE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SCALE_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SCALE_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ROTATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SKEW", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SKEW_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "SKEW_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "matchName", "Ljava/lang/String;", null, null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
methodVisitor.visitParameter(null, 32768);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "(Ljava/lang/String;)V", null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 0);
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
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(53, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "matchName", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(54, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("matchName", "Ljava/lang/String;", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(57, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "name", "()Ljava/lang/String;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "matchName", "Ljava/lang/String;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(58, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, label0, label3, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "matchName", "()Ljava/lang/String;", null, null);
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
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "matchName", "Ljava/lang/String;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "interpolationType", "()Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "ordinal", "()I", false);
Label label1 = new Label();
Label label2 = new Label();
Label label3 = new Label();
Label label4 = new Label();
methodVisitor.visitTableSwitchInsn(2, 10, label2, new Label[] { label1, label1, label2, label3, label3, label2, label2, label4, label4 });
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(69, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "TRANSLATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(72, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SCALE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(75, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SKEW", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(77, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, label0, label5, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "MATRIX", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "TRANSLATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "TRANSLATE_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "TRANSLATE_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SCALE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SCALE_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SCALE_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "ROTATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SKEW", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SKEW_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SKEW_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("MATRIX");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "MATRIX", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("TRANSLATE");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "TRANSLATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("TRANSLATE_X");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitLdcInsn("translateX");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "TRANSLATE_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(41, label3);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("TRANSLATE_Y");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitLdcInsn("translateY");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "TRANSLATE_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(42, label4);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SCALE");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SCALE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(43, label5);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SCALE_X");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitLdcInsn("scaleX");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SCALE_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(44, label6);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SCALE_Y");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitLdcInsn("scaleY");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SCALE_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(45, label7);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ROTATE");
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "ROTATE", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(46, label8);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SKEW");
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SKEW", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(47, label9);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SKEW_X");
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitLdcInsn("skewX");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SKEW_X", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(48, label10);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("SKEW_Y");
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitLdcInsn("skewY");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "SKEW_Y", "Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(37, label11);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/transform/TransformPart$TransformType;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
