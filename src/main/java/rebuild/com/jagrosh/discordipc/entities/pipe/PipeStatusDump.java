package rebuild.com.jagrosh.discordipc.entities.pipe;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/entities/pipe/PipeStatus.class
public final class PipeStatusDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "Ljava/lang/Enum<Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;>;", "java/lang/Enum", null);

classWriter.visitSource("PipeStatus.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "UNINITIALIZED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CONNECTING", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CONNECTED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CLOSING", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CLOSED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "DISCONNECTED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "$VALUES", "[Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/jagrosh/discordipc/entities/pipe/PipeStatus");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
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
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(27, label0);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/jagrosh/discordipc/entities/pipe/PipeStatus");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "UNINITIALIZED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "CONNECTING", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "CONNECTED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "CLOSING", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "CLOSED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "DISCONNECTED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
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
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/pipe/PipeStatus");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("UNINITIALIZED");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "UNINITIALIZED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(41, label1);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/pipe/PipeStatus");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CONNECTING");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "CONNECTING", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(52, label2);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/pipe/PipeStatus");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CONNECTED");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "CONNECTED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(59, label3);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/pipe/PipeStatus");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CLOSING");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "CLOSING", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(67, label4);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/pipe/PipeStatus");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CLOSED");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "CLOSED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(81, label5);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/entities/pipe/PipeStatus");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("DISCONNECTED");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "DISCONNECTED", "Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(27, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "$values", "()[Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/entities/pipe/PipeStatus", "$VALUES", "[Lcom/jagrosh/discordipc/entities/pipe/PipeStatus;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
