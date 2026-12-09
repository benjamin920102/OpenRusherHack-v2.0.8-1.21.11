package rebuild.com.github.weisj.jsvg.rh.attributes.font;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight.class
public final class PredefinedFontWeightDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER | ACC_ENUM | ACC_ABSTRACT, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Ljava/lang/Enum<Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;>;Lcom/github/weisj/jsvg/rh/attributes/font/FontWeight;", "java/lang/Enum", new String[] { "com/github/weisj/jsvg/rh/attributes/font/FontWeight" });

classWriter.visitSource("PredefinedFontWeight.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/google/errorprone/annotations/Immutable;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$1", null, null, ACC_FINAL | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$2", null, null, ACC_FINAL | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$3", null, null, ACC_FINAL | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$4", null, null, ACC_FINAL | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$5", null, null, ACC_FINAL | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Normal", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Bold", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Bolder", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Lighter", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Number", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "NORMAL_WEIGHT", "I", null, new Integer(400));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "BOLD_WEIGHT", "I", null, new Integer(700));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
methodVisitor.visitParameter(null, 32768);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(26, label0);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Normal", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Bold", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Bolder", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Lighter", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Number", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_SYNTHETIC, "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$1;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x0", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("x1", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("x2", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$1;", null, label0, label1, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(28, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$1");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Normal");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$1", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Normal", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$2");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Bold");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$2", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Bold", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(40, label2);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$3");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Bolder");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$3", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Bolder", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(48, label3);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$4");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Lighter");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$4", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Lighter", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(56, label4);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$5");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Number");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight$5", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "Number", "Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(26, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/font/PredefinedFontWeight;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
