package rebuild.com.github.weisj.jsvg.rh.nodes.container;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult.class
public final class BaseContainerNode$CategoryCheckResultDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "Ljava/lang/Enum<Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;>;", "java/lang/Enum", null);

classWriter.visitSource("BaseContainerNode.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode", "CategoryCheckResult", ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Allowed", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Denied", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "Excluded", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "$VALUES", "[Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", null, null);
methodVisitor.visitParameter(null, 32768);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult");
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
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "Allowed", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "Denied", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "Excluded", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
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
methodVisitor.visitLineNumber(106, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Allowed");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "Allowed", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(110, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Denied");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "Denied", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(114, label2);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Excluded");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "Excluded", "Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(102, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "$values", "()[Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult", "$VALUES", "[Lcom/github/weisj/jsvg/rh/nodes/container/BaseContainerNode$CategoryCheckResult;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
