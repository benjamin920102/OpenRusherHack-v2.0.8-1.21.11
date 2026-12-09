package rebuild.org.rusherhack.client.api.accessors.gui;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/client/api/accessors/gui/IMixinScreen.class
public final class IMixinScreenDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/rusherhack/client/api/accessors/gui/IMixinScreen", null, "java/lang/Object", null);

classWriter.visitSource("IMixinScreen.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Lorg/spongepowered/asm/mixin/Mixin;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, Type.getType("Lnet/minecraft/class_437;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "isInitialized", "()Z", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/gen/Accessor;", true);
annotationVisitor0.visit("value", "initialized");
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "invokeAddRenderableWidget", "(Lnet/minecraft/class_364;)Lnet/minecraft/class_364;", "<T::Lnet/minecraft/class_364;:Lnet/minecraft/class_4068;:Lnet/minecraft/class_6379;>(TT;)TT;", null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/gen/Invoker;", true);
annotationVisitor0.visit("value", "addRenderableWidget");
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "invokeRemoveWidget", "(Lnet/minecraft/class_364;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/spongepowered/asm/mixin/gen/Invoker;", true);
annotationVisitor0.visit("value", "removeWidget");
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
