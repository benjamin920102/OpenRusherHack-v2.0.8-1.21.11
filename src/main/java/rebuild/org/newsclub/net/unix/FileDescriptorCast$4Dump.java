package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/FileDescriptorCast$4.class
public final class FileDescriptorCast$4Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "org/newsclub/net/unix/FileDescriptorCast$4", null, "org/newsclub/net/unix/FileDescriptorCast$CastingProviderMap", null);

classWriter.visitSource("FileDescriptorCast.java", null);

classWriter.visitOuterClass("org/newsclub/net/unix/FileDescriptorCast", "registerCastingProviders", "(Lorg/newsclub/net/unix/AFAddressFamilyConfig;)V");

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$4", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$CastingProviderMap", "org/newsclub/net/unix/FileDescriptorCast", "CastingProviderMap", ACC_PRIVATE | ACC_STATIC | ACC_ABSTRACT);

classWriter.visitInnerClass("org/newsclub/net/unix/FileDescriptorCast$CastingProvider", "org/newsclub/net/unix/FileDescriptorCast", "CastingProvider", ACC_PRIVATE | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/newsclub/net/unix/AFDatagramSocket$Constructor", "org/newsclub/net/unix/AFDatagramSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "val$config", "Lorg/newsclub/net/unix/AFAddressFamilyConfig;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "val$datagramSocketClass", "Ljava/lang/Class;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lorg/newsclub/net/unix/AFAddressFamilyConfig;Ljava/lang/Class;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(240, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/FileDescriptorCast$4", "val$config", "Lorg/newsclub/net/unix/AFAddressFamilyConfig;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/FileDescriptorCast$4", "val$datagramSocketClass", "Ljava/lang/Class;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/FileDescriptorCast$CastingProviderMap", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/FileDescriptorCast$4;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "addProviders", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(245, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/FileDescriptorCast", "access$100", "()Lorg/newsclub/net/unix/FileDescriptorCast$CastingProviderMap;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$4", "addProviders", "(Lorg/newsclub/net/unix/FileDescriptorCast$CastingProviderMap;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(247, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/FileDescriptorCast$4", "val$config", "Lorg/newsclub/net/unix/AFAddressFamilyConfig;");
methodVisitor.visitInvokeDynamicInsn("provideAs", "(Lorg/newsclub/net/unix/AFAddressFamilyConfig;)Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "org/newsclub/net/unix/FileDescriptorCast$4", "lambda$addProviders$0", "(Lorg/newsclub/net/unix/AFAddressFamilyConfig;Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Lorg/newsclub/net/unix/AFDatagramSocket;", false), Type.getType("(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Lorg/newsclub/net/unix/AFDatagramSocket;")});
methodVisitor.visitVarInsn(ASTORE, 1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(251, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/FileDescriptorCast$4", "val$datagramSocketClass", "Ljava/lang/Class;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$4", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(253, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/FileDescriptorCast$4", "val$config", "Lorg/newsclub/net/unix/AFAddressFamilyConfig;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFAddressFamilyConfig", "datagramChannelClass", "()Ljava/lang/Class;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInvokeDynamicInsn("provideAs", "(Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/lang/Object;"), new Handle(Opcodes.H_INVOKESTATIC, "org/newsclub/net/unix/FileDescriptorCast$4", "lambda$addProviders$1", "(Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/lang/Object;", false), Type.getType("(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/lang/Object;")});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast$4", "addProvider", "(Ljava/lang/Class;Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(255, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/FileDescriptorCast$4;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("cpDatagramSocket", "Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;", "Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider<Lorg/newsclub/net/unix/AFDatagramSocket<TA;>;>;", label2, label5, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$addProviders$1", "(Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/lang/Object;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(253, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFDatagramSocket;"));
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/newsclub/net/unix/FileDescriptorCast$CastingProvider", "provideAs", "(Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFDatagramSocket");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(254, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramSocket", "getChannel", "()Lorg/newsclub/net/unix/AFDatagramChannel;", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(253, label2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("cpDatagramSocket", "Lorg/newsclub/net/unix/FileDescriptorCast$CastingProvider;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("fdc", "Lorg/newsclub/net/unix/FileDescriptorCast;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("desiredType", "Ljava/lang/Class;", null, label0, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$addProviders$0", "(Lorg/newsclub/net/unix/AFAddressFamilyConfig;Lorg/newsclub/net/unix/FileDescriptorCast;Ljava/lang/Class;)Lorg/newsclub/net/unix/AFDatagramSocket;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(248, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFAddressFamilyConfig", "datagramSocketConstructor", "()Lorg/newsclub/net/unix/AFDatagramSocket$Constructor;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(249, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/FileDescriptorCast", "getFileDescriptor", "()Ljava/io/FileDescriptor;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/FileDescriptorCast", "access$200", "(Lorg/newsclub/net/unix/FileDescriptorCast;)I", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/FileDescriptorCast", "access$300", "(Lorg/newsclub/net/unix/FileDescriptorCast;)I", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(248, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFDatagramSocket", "newInstance", "(Lorg/newsclub/net/unix/AFDatagramSocket$Constructor;Ljava/io/FileDescriptor;II)Lorg/newsclub/net/unix/AFDatagramSocket;", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("config", "Lorg/newsclub/net/unix/AFAddressFamilyConfig;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("fdc", "Lorg/newsclub/net/unix/FileDescriptorCast;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("desiredType", "Ljava/lang/Class;", null, label0, label3, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
