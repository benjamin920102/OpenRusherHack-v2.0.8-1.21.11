package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFUNIXSocketCapability.class
public final class AFUNIXSocketCapabilityDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM | ACC_DEPRECATED, "org/newsclub/net/unix/AFUNIXSocketCapability", "Ljava/lang/Enum<Lorg/newsclub/net/unix/AFUNIXSocketCapability;>;", "java/lang/Enum", null);

classWriter.visitSource("AFUNIXSocketCapability.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/Deprecated;", true);
annotationVisitor0.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_PEER_CREDENTIALS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_ANCILLARY_MESSAGES", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_FILE_DESCRIPTORS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_ABSTRACT_NAMESPACE", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_DATAGRAMS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_NATIVE_SOCKETPAIR", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "bitmask", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "$VALUES", "[Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lorg/newsclub/net/unix/AFUNIXSocketCapability;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFUNIXSocketCapability;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketCapability");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;II)V", "(I)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(62, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(63, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ISHL);
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/AFUNIXSocketCapability", "bitmask", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(64, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("bit", "I", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "getBitmask", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(67, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFUNIXSocketCapability", "bitmask", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lorg/newsclub/net/unix/AFUNIXSocketCapability;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitTypeInsn(ANEWARRAY, "org/newsclub/net/unix/AFUNIXSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_PEER_CREDENTIALS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_ANCILLARY_MESSAGES", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_FILE_DESCRIPTORS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_ABSTRACT_NAMESPACE", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_DATAGRAMS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_NATIVE_SOCKETPAIR", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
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
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_PEER_CREDENTIALS");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_PEER_CREDENTIALS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(39, label1);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_ANCILLARY_MESSAGES");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_ANCILLARY_MESSAGES", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(42, label2);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_FILE_DESCRIPTORS");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_FILE_DESCRIPTORS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(45, label3);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_ABSTRACT_NAMESPACE");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_ABSTRACT_NAMESPACE", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(48, label4);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_DATAGRAMS");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_DATAGRAMS", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(56, label5);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_NATIVE_SOCKETPAIR");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "CAPABILITY_NATIVE_SOCKETPAIR", "Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(31, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "$values", "()[Lorg/newsclub/net/unix/AFUNIXSocketCapability;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSocketCapability", "$VALUES", "[Lorg/newsclub/net/unix/AFUNIXSocketCapability;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
