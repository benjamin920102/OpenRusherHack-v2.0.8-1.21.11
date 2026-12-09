package rebuild.com.jagrosh.discordipc;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/IPCListener.class
public final class IPCListenerDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "com/jagrosh/discordipc/IPCListener", null, "java/lang/Object", null);

classWriter.visitSource("IPCListener.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onPacketSent", "(Lcom/jagrosh/discordipc/IPCClient;Lcom/jagrosh/discordipc/entities/Packet;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onPacketReceived", "(Lcom/jagrosh/discordipc/IPCClient;Lcom/jagrosh/discordipc/entities/Packet;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onActivityJoin", "(Lcom/jagrosh/discordipc/IPCClient;Ljava/lang/String;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onActivitySpectate", "(Lcom/jagrosh/discordipc/IPCClient;Ljava/lang/String;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onActivityJoinRequest", "(Lcom/jagrosh/discordipc/IPCClient;Ljava/lang/String;Lcom/jagrosh/discordipc/entities/User;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onReady", "(Lcom/jagrosh/discordipc/IPCClient;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onClose", "(Lcom/jagrosh/discordipc/IPCClient;Lcom/google/gson/JsonObject;)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "onDisconnect", "(Lcom/jagrosh/discordipc/IPCClient;Ljava/lang/Throwable;)V", null, null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
