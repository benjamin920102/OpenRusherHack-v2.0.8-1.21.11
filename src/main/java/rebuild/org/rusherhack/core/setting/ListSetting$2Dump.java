package rebuild.org.rusherhack.core.setting;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/core/setting/ListSetting$2.class
public final class ListSetting$2Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/rusherhack/core/setting/ListSetting$2", "Lorg/rusherhack/core/setting/Setting$SettingCommand<Lorg/rusherhack/core/setting/ListSetting<TT;>;>;", "org/rusherhack/core/setting/Setting$SettingCommand", null);

classWriter.visitSource("ListSetting.java", null);

classWriter.visitNestHost("org/rusherhack/core/setting/ListSetting");

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Lorg/rusherhack/core/setting/ListSetting;Lorg/rusherhack/core/command/AbstractCommand;Lorg/rusherhack/core/setting/ListSetting;)V", null, null);
methodVisitor.visitCode();
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(195, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/core/setting/Setting$SettingCommand", "<init>", "(Lorg/rusherhack/core/command/AbstractCommand;Lorg/rusherhack/core/setting/Setting;)V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
