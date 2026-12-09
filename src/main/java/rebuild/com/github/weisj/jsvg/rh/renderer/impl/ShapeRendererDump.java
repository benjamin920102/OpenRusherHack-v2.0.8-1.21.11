package rebuild.com.github.weisj.jsvg.rh.renderer.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer.class
public final class ShapeRendererDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
new Part2(classWriter).emit();
new Part3(classWriter).emit();
new Part4(classWriter).emit();
new Part5(classWriter).emit();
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", null, "java/lang/Object", null);
classWriter.visitSource("ShapeRenderer.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "ShapePaintContext", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", "com/github/weisj/jsvg/rh/renderer/output/Output", "SafeState", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "com/github/weisj/jsvg/rh/attributes/PaintOrder", "Phase", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "Accessor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$1", null, null, ACC_STATIC | ACC_SYNTHETIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "PaintShape", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "ShapeMarkerInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "PaintWithOpacity", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", "com/github/weisj/jsvg/rh/attributes/MarkerOrientation", "MarkerType", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("java/awt/geom/Path2D$Float", "java/awt/geom/Path2D", "Float", ACC_PUBLIC | ACC_STATIC);
classWriter.visitInnerClass("java/awt/geom/Rectangle2D$Float", "java/awt/geom/Rectangle2D", "Float", ACC_PUBLIC | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "DEBUG_MARKERS", "Z", null, new Integer(0));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$assertionsDisabled", "Z", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "renderWithPaintOrder", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;ZLcom/github/weisj/jsvg/rh/attributes/PaintOrder;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369426432, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(5, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(107, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "access$000", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;)Ljava/util/Set;", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(108, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "access$000", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;)Ljava/util/Set;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(109, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "access$100", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;)Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "access$200", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;)Ljava/awt/geom/AffineTransform;", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(108, label3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/VectorEffect", "applyEffects", "(Ljava/util/Set;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/AffineTransform;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(110, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "safeState", "()Lcom/github/weisj/jsvg/rh/renderer/output/Output$SafeState;", true);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(113, label5);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 8);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(114, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/PaintOrder", "phases", "()[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 10);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 11);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 12, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "java/util/Set", "com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", Opcodes.INTEGER, "[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 11);
methodVisitor.visitVarInsn(ILOAD, 10);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label8);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ILOAD, 11);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 12);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(116, label9);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "access$100", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;)Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "deriveForChildGraphics", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", true);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(117, label10);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$1", "$SwitchMap$com$github$weisj$jsvg$attributes$PaintOrder$Phase", "[I");
methodVisitor.visitVarInsn(ALOAD, 12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "ordinal", "()I", false);
methodVisitor.visitInsn(IALOAD);
Label label11 = new Label();
Label label12 = new Label();
Label label13 = new Label();
Label label14 = new Label();
methodVisitor.visitTableSwitchInsn(1, 3, label14, new Label[] { label11, label12, label13 });
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(119, label11);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "com/github/weisj/jsvg/rh/renderer/RenderContext"}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 1);
Label label15 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label15);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(120, label16);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "renderShapeFill", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)V", false);
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(122, label15);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ISTORE, 8);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(123, label17);
methodVisitor.visitJumpInsn(GOTO, label14);
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(125, label12);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ASTORE, 14);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(126, label18);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
methodVisitor.visitVarInsn(ASTORE, 15);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(127, label19);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/VectorEffect", "NonScalingStroke", "Lcom/github/weisj/jsvg/rh/attributes/VectorEffect;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "contains", "(Ljava/lang/Object;)Z", true);
Label label20 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label20);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/VectorEffect", "NonScalingSize", "Lcom/github/weisj/jsvg/rh/attributes/VectorEffect;");
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(128, label21);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "contains", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitJumpInsn(IFNE, label20);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(129, label22);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(130, label23);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "access$400", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;)Ljava/awt/Stroke;", false);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
Label label24 = new Label();
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(129, label24);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/VectorEffect", "applyNonScalingStroke", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/Stroke;Ljava/awt/Shape;)Ljava/awt/Shape;", false);
methodVisitor.visitVarInsn(ASTORE, 16);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(131, label25);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 16);
methodVisitor.visitVarInsn(ALOAD, 16);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/Shape", "getBounds2D", "()Ljava/awt/geom/Rectangle2D;", true);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "<init>", "(Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitVarInsn(ASTORE, 14);
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(133, label20);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "java/awt/Shape"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 15);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(134, label26);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$500", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "<init>", "(Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(135, label27);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "access$400", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;)Ljava/awt/Stroke;", false);
methodVisitor.visitVarInsn(ILOAD, 8);
Label label28 = new Label();
methodVisitor.visitJumpInsn(IFNE, label28);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitJumpInsn(IFEQ, label28);
methodVisitor.visitInsn(ICONST_1);
Label label29 = new Label();
methodVisitor.visitJumpInsn(GOTO, label29);
methodVisitor.visitLabel(label28);
methodVisitor.visitFrame(Opcodes.F_FULL, 16, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "java/util/Set", "com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", Opcodes.INTEGER, "[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", Opcodes.INTEGER, Opcodes.INTEGER, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "java/awt/Shape"}, 5, new Object[] {"com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "java/awt/Stroke"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(133, label29);
methodVisitor.visitFrame(Opcodes.F_FULL, 16, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "java/util/Set", "com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", Opcodes.INTEGER, "[Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", Opcodes.INTEGER, Opcodes.INTEGER, "com/github/weisj/jsvg/rh/attributes/PaintOrder$Phase", "com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "java/awt/Shape"}, 6, new Object[] {"com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "java/awt/Stroke", Opcodes.INTEGER});
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "renderShapeStroke", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Ljava/awt/Stroke;Z)V", false);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(137, label30);
methodVisitor.visitJumpInsn(GOTO, label14);
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(139, label13);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitJumpInsn(IFNULL, label14);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "renderMarkers", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)V", false);
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(142, label14);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", "restore", "()V", true);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(114, label31);
methodVisitor.visitIincInsn(11, 1);
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(144, label8);
methodVisitor.visitFrame(Opcodes.F_FULL, 9, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/attributes/PaintOrder", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "java/util/Set", "com/github/weisj/jsvg/rh/renderer/output/Output$SafeState", Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitInsn(RETURN);
Label label32 = new Label();
methodVisitor.visitLabel(label32);
methodVisitor.visitLocalVariable("stroked", "Ljava/awt/Shape;", null, label25, label20, 16);
methodVisitor.visitLocalVariable("strokeShape", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label18, label13, 14);
methodVisitor.visitLocalVariable("shape", "Ljava/awt/Shape;", null, label19, label13, 15);
methodVisitor.visitLocalVariable("phaseContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label10, label31, 13);
methodVisitor.visitLocalVariable("phase", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder$Phase;", null, label9, label31, 12);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label32, 0);
methodVisitor.visitLocalVariable("canBeFilledHint", "Z", null, label0, label32, 1);
methodVisitor.visitLocalVariable("paintOrder", "Lcom/github/weisj/jsvg/rh/attributes/PaintOrder;", null, label0, label32, 2);
methodVisitor.visitLocalVariable("shapePaintContext", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapePaintContext;", null, label0, label32, 3);
methodVisitor.visitLocalVariable("paintShape", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label0, label32, 4);
methodVisitor.visitLocalVariable("markerInfo", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;", null, label0, label32, 5);
methodVisitor.visitLocalVariable("vectorEffects", "Ljava/util/Set;", "Ljava/util/Set<Lcom/github/weisj/jsvg/rh/attributes/VectorEffect;>;", label1, label32, 6);
methodVisitor.visitLocalVariable("safeState", "Lcom/github/weisj/jsvg/rh/renderer/output/Output$SafeState;", null, label5, label32, 7);
methodVisitor.visitLocalVariable("fillPainted", "Z", null, label6, label32, 8);
methodVisitor.visitMaxs(6, 17);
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
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "renderMarkers", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(148, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$600", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/Marker;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$700", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/Marker;", false);
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$800", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/Marker;", false);
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(149, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/Shape", "getPathIterator", "(Ljava/awt/geom/AffineTransform;)Ljava/awt/geom/PathIterator;", true);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "renderMarkersImpl", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/PathIterator;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(150, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("paintShape", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label0, label3, 2);
methodVisitor.visitLocalVariable("markerInfo", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;", null, label0, label3, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "renderShapeStroke", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Ljava/awt/Stroke;Z)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(155, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "strokePaint", "()Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "strokeOpacity", "()F", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "<init>", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;FLcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$1;)V", false);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(156, label1);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label2);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "isVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", false);
Label label3 = new Label();
methodVisitor.visitJumpInsn(IFNE, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity"}, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(157, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "access$1000", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity;)F", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "applyOpacity", "(F)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(158, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "setStroke", "(Ljava/awt/Stroke;)V", true);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(160, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ILOAD, 5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(161, label6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "computeEffectiveStrokeShape", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Ljava/awt/Stroke;Z)Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", false);
methodVisitor.visitVarInsn(ASTORE, 7);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(163, label7);
methodVisitor.visitVarInsn(ALOAD, 7);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(164, label9);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "access$1100", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
methodVisitor.visitVarInsn(ALOAD, 7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$500", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/paint/SVGPaint", "fillShape", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", true);
Label label10 = new Label();
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(166, label8);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "access$1100", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$500", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/paint/SVGPaint", "drawShape", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", true);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(169, label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("paintShape", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label0, label11, 2);
methodVisitor.visitLocalVariable("strokeShape", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label0, label11, 3);
methodVisitor.visitLocalVariable("stroke", "Ljava/awt/Stroke;", null, label0, label11, 4);
methodVisitor.visitLocalVariable("willBeFilledAfterwards", "Z", null, label0, label11, 5);
methodVisitor.visitLocalVariable("paintWithOpacity", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity;", null, label1, label11, 6);
methodVisitor.visitLocalVariable("strokeShapeToPaint", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label7, label11, 7);
methodVisitor.visitMaxs(6, 8);
methodVisitor.visitEnd();
}
}
}
private static final class Part3 implements Opcodes {
final ClassWriter classWriter;
Part3(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "computeEffectiveStrokeShape", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;Ljava/awt/Stroke;Z)Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(6, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(174, label0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ASTORE, 6);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(176, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "hasMaskedPaint", "()Z", true);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(178, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "fillPaint", "()Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/paint/SVGPaint", "isVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", true);
methodVisitor.visitJumpInsn(IFEQ, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(179, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "fillOpacity", "()F", false);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCMPL);
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(180, label5);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "currentOpacity", "()F", true);
methodVisitor.visitInsn(FCONST_1);
methodVisitor.visitInsn(FCMPL);
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitInsn(ICONST_1);
Label label6 = new Label();
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape"}, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 7);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(181, label7);
methodVisitor.visitVarInsn(ILOAD, 7);
Label label8 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label8);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(182, label9);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Area");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label10);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(183, label11);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
Label label12 = new Label();
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(184, label10);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "java/awt/Stroke", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", Opcodes.INTEGER}, 2, new Object[] {label9, label9});
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/Stroke", "createStrokedShape", "(Ljava/awt/Shape;)Ljava/awt/Shape;", true);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_FULL, 8, new Object[] {"com/github/weisj/jsvg/rh/renderer/RenderContext", "com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "java/awt/Stroke", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", Opcodes.INTEGER}, 3, new Object[] {label9, label9, "java/awt/Shape"});
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Area", "<init>", "(Ljava/awt/Shape;)V", false);
methodVisitor.visitVarInsn(ASTORE, 8);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(185, label13);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Area");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Area", "<init>", "(Ljava/awt/Shape;)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Area", "subtract", "(Ljava/awt/geom/Area;)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(186, label14);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$500", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(187, label15);
methodVisitor.visitVarInsn(ALOAD, 9);
Label label16 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label16);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(188, label17);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(INSTANCEOF, "java/awt/BasicStroke");
Label label18 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label18);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(189, label19);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitTypeInsn(CHECKCAST, "java/awt/BasicStroke");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/BasicStroke", "getLineWidth", "()F", false);
methodVisitor.visitInsn(FCONST_2);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/geometry/util/GeometryUtil", "grow", "(Ljava/awt/geom/Rectangle2D;D)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
methodVisitor.visitJumpInsn(GOTO, label16);
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(191, label18);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"java/awt/geom/Area", "java/awt/geom/Rectangle2D"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Area", "getBounds2D", "()Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitVarInsn(ASTORE, 9);
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(194, label16);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 8);
methodVisitor.visitVarInsn(ALOAD, 9);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "<init>", "(Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", false);
methodVisitor.visitVarInsn(ASTORE, 6);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(196, label8);
methodVisitor.visitFrame(Opcodes.F_CHOP,2, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 6);
methodVisitor.visitInsn(ARETURN);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLocalVariable("s", "Ljava/awt/geom/Area;", null, label13, label8, 8);
methodVisitor.visitLocalVariable("strokedBounds", "Ljava/awt/geom/Rectangle2D;", null, label15, label8, 9);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label20, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label20, 1);
methodVisitor.visitLocalVariable("paintShape", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label0, label20, 2);
methodVisitor.visitLocalVariable("strokeShape", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label0, label20, 3);
methodVisitor.visitLocalVariable("stroke", "Ljava/awt/Stroke;", null, label0, label20, 4);
methodVisitor.visitLocalVariable("willBeFilledAfterwards", "Z", null, label0, label20, 5);
methodVisitor.visitLocalVariable("strokeShapeToPaint", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label1, label20, 6);
methodVisitor.visitLocalVariable("removeFillArea", "Z", null, label7, label20, 7);
methodVisitor.visitMaxs(4, 10);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "renderShapeFill", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(201, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "fillPaint", "()Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "fillOpacity", "()F", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "<init>", "(Lcom/github/weisj/jsvg/rh/paint/SVGPaint;FLcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$1;)V", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(202, label1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "isVisible", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Z", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(203, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "access$1000", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity;)F", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "applyOpacity", "(F)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(204, label3);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity", "access$1100", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity;)Lcom/github/weisj/jsvg/rh/paint/SVGPaint;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/Shape;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape", "access$500", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;)Ljava/awt/geom/Rectangle2D;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/paint/SVGPaint", "fillShape", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/Shape;Ljava/awt/geom/Rectangle2D;)V", true);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(205, label4);
methodVisitor.visitInsn(RETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("paintShape", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintShape;", null, label0, label5, 2);
methodVisitor.visitLocalVariable("paintWithOpacity", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$PaintWithOpacity;", null, label1, label5, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
}
}
private static final class Part4 implements Opcodes {
final ClassWriter classWriter;
Part4(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "renderMarkersImpl", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/geom/PathIterator;Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(209, label0);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(NEWARRAY, T_FLOAT);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(211, label1);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(212, label2);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(213, label3);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FSTORE, 7);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(214, label4);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FSTORE, 8);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(216, label5);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FSTORE, 9);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(217, label6);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FSTORE, 10);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(221, label7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$600", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/Marker;", false);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(222, label8);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$700", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/Marker;", false);
methodVisitor.visitVarInsn(ASTORE, 14);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(223, label9);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$800", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/Marker;", false);
methodVisitor.visitVarInsn(ASTORE, 15);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(225, label10);
methodVisitor.visitVarInsn(ALOAD, 14);
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label11);
methodVisitor.visitVarInsn(ALOAD, 15);
methodVisitor.visitJumpInsn(IFNONNULL, label11);
methodVisitor.visitInsn(ICONST_1);
Label label12 = new Label();
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_FULL, 16, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "java/awt/geom/PathIterator", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "[F", Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.TOP, Opcodes.TOP, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/nodes/Marker"}, 0, new Object[] {});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 16);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(227, label13);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ASTORE, 17);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(228, label14);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ASTORE, 18);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(230, label15);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {Opcodes.INTEGER, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/geom/PathIterator", "isDone", "()Z", true);
Label label16 = new Label();
methodVisitor.visitJumpInsn(IFNE, label16);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(231, label17);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/geom/PathIterator", "currentSegment", "([F)I", true);
methodVisitor.visitVarInsn(ISTORE, 19);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(232, label18);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/geom/PathIterator", "next", "()V", true);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(234, label19);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/geom/PathIterator", "isDone", "()Z", true);
Label label20 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label20);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(235, label21);
methodVisitor.visitVarInsn(ALOAD, 15);
Label label22 = new Label();
methodVisitor.visitJumpInsn(GOTO, label22);
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(236, label20);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitLabel(label22);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/nodes/Marker"});
methodVisitor.visitVarInsn(ASTORE, 20);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(237, label23);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/awt/geom/PathIterator", "isDone", "()Z", true);
Label label24 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label24);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(238, label25);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", "END", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;");
Label label26 = new Label();
methodVisitor.visitJumpInsn(GOTO, label26);
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(239, label24);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"com/github/weisj/jsvg/rh/nodes/Marker"}, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", "MID", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;");
methodVisitor.visitLabel(label26);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType"});
methodVisitor.visitVarInsn(ASTORE, 21);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(241, label27);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FSTORE, 22);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(242, label28);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(FSTORE, 23);
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(243, label29);
methodVisitor.visitVarInsn(FLOAD, 9);
methodVisitor.visitVarInsn(FSTORE, 24);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(244, label30);
methodVisitor.visitVarInsn(FLOAD, 10);
methodVisitor.visitVarInsn(FSTORE, 25);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLineNumber(246, label31);
methodVisitor.visitVarInsn(ILOAD, 19);
Label label32 = new Label();
Label label33 = new Label();
Label label34 = new Label();
Label label35 = new Label();
Label label36 = new Label();
Label label37 = new Label();
methodVisitor.visitTableSwitchInsn(0, 4, label37, new Label[] { label32, label33, label34, label35, label36 });
methodVisitor.visitLabel(label32);
methodVisitor.visitLineNumber(248, label32);
methodVisitor.visitFrame(Opcodes.F_FULL, 26, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "java/awt/geom/PathIterator", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "[F", Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.TOP, Opcodes.TOP, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/nodes/Marker", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT}, 0, new Object[] {});
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FSTORE, 9);
Label label38 = new Label();
methodVisitor.visitLabel(label38);
methodVisitor.visitLineNumber(249, label38);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FSTORE, 10);
Label label39 = new Label();
methodVisitor.visitLabel(label39);
methodVisitor.visitLineNumber(250, label39);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FSTORE, 7);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label40 = new Label();
methodVisitor.visitLabel(label40);
methodVisitor.visitLineNumber(251, label40);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FSTORE, 8);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label41 = new Label();
methodVisitor.visitLabel(label41);
methodVisitor.visitLineNumber(252, label41);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$1200", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Z", false);
Label label42 = new Label();
methodVisitor.visitJumpInsn(IFNE, label42);
methodVisitor.visitVarInsn(ALOAD, 17);
Label label43 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label43);
methodVisitor.visitLabel(label42);
methodVisitor.visitLineNumber(253, label42);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(ASTORE, 20);
Label label44 = new Label();
methodVisitor.visitLabel(label44);
methodVisitor.visitLineNumber(254, label44);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", "START", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;");
methodVisitor.visitVarInsn(ASTORE, 21);
methodVisitor.visitLabel(label43);
methodVisitor.visitLineNumber(256, label43);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 17);
Label label45 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label45);
Label label46 = new Label();
methodVisitor.visitLabel(label46);
methodVisitor.visitLineNumber(257, label46);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$1300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 18);
methodVisitor.visitVarInsn(ALOAD, 17);
methodVisitor.visitVarInsn(FLOAD, 22);
methodVisitor.visitVarInsn(FLOAD, 23);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(FLOAD, 24);
methodVisitor.visitVarInsn(FLOAD, 25);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "paintSingleMarker", "(Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;Lcom/github/weisj/jsvg/rh/nodes/Marker;FFFFFF)V", false);
Label label47 = new Label();
methodVisitor.visitLabel(label47);
methodVisitor.visitLineNumber(259, label47);
methodVisitor.visitVarInsn(ILOAD, 16);
methodVisitor.visitJumpInsn(IFEQ, label45);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label45);
methodVisitor.visitLineNumber(261, label45);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 20);
methodVisitor.visitVarInsn(ASTORE, 17);
Label label48 = new Label();
methodVisitor.visitLabel(label48);
methodVisitor.visitLineNumber(262, label48);
methodVisitor.visitVarInsn(ALOAD, 21);
methodVisitor.visitVarInsn(ASTORE, 18);
Label label49 = new Label();
methodVisitor.visitLabel(label49);
methodVisitor.visitLineNumber(263, label49);
methodVisitor.visitJumpInsn(GOTO, label15);
methodVisitor.visitLabel(label33);
methodVisitor.visitLineNumber(265, label33);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FSTORE, 9);
methodVisitor.visitVarInsn(FSTORE, 11);
Label label50 = new Label();
methodVisitor.visitLabel(label50);
methodVisitor.visitLineNumber(266, label50);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FSTORE, 10);
methodVisitor.visitVarInsn(FSTORE, 12);
Label label51 = new Label();
methodVisitor.visitLabel(label51);
methodVisitor.visitLineNumber(267, label51);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label52 = new Label();
methodVisitor.visitLabel(label52);
methodVisitor.visitLineNumber(268, label52);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label53 = new Label();
methodVisitor.visitLabel(label53);
methodVisitor.visitLineNumber(269, label53);
Label label54 = new Label();
methodVisitor.visitJumpInsn(GOTO, label54);
methodVisitor.visitLabel(label34);
methodVisitor.visitLineNumber(271, label34);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 11);
Label label55 = new Label();
methodVisitor.visitLabel(label55);
methodVisitor.visitLineNumber(272, label55);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 12);
Label label56 = new Label();
methodVisitor.visitLabel(label56);
methodVisitor.visitLineNumber(273, label56);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 9);
Label label57 = new Label();
methodVisitor.visitLabel(label57);
methodVisitor.visitLineNumber(274, label57);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 10);
Label label58 = new Label();
methodVisitor.visitLabel(label58);
methodVisitor.visitLineNumber(275, label58);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label59 = new Label();
methodVisitor.visitLabel(label59);
methodVisitor.visitLineNumber(276, label59);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label60 = new Label();
methodVisitor.visitLabel(label60);
methodVisitor.visitLineNumber(277, label60);
methodVisitor.visitJumpInsn(GOTO, label54);
methodVisitor.visitLabel(label35);
methodVisitor.visitLineNumber(279, label35);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 11);
Label label61 = new Label();
methodVisitor.visitLabel(label61);
methodVisitor.visitLineNumber(280, label61);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 12);
Label label62 = new Label();
methodVisitor.visitLabel(label62);
methodVisitor.visitLineNumber(281, label62);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 9);
Label label63 = new Label();
methodVisitor.visitLabel(label63);
methodVisitor.visitLineNumber(282, label63);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitVarInsn(FSTORE, 10);
Label label64 = new Label();
methodVisitor.visitLabel(label64);
methodVisitor.visitLineNumber(283, label64);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label65 = new Label();
methodVisitor.visitLabel(label65);
methodVisitor.visitLineNumber(284, label65);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(FALOAD);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label66 = new Label();
methodVisitor.visitLabel(label66);
methodVisitor.visitLineNumber(285, label66);
methodVisitor.visitJumpInsn(GOTO, label54);
methodVisitor.visitLabel(label36);
methodVisitor.visitLineNumber(287, label36);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FSTORE, 9);
methodVisitor.visitVarInsn(FSTORE, 11);
Label label67 = new Label();
methodVisitor.visitLabel(label67);
methodVisitor.visitLineNumber(288, label67);
methodVisitor.visitVarInsn(FLOAD, 8);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitInsn(FSUB);
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FSTORE, 10);
methodVisitor.visitVarInsn(FSTORE, 12);
Label label68 = new Label();
methodVisitor.visitLabel(label68);
methodVisitor.visitLineNumber(289, label68);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitVarInsn(FSTORE, 5);
Label label69 = new Label();
methodVisitor.visitLabel(label69);
methodVisitor.visitLineNumber(290, label69);
methodVisitor.visitVarInsn(FLOAD, 8);
methodVisitor.visitVarInsn(FSTORE, 6);
Label label70 = new Label();
methodVisitor.visitLabel(label70);
methodVisitor.visitLineNumber(291, label70);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$1200", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label54);
Label label71 = new Label();
methodVisitor.visitLabel(label71);
methodVisitor.visitLineNumber(292, label71);
methodVisitor.visitVarInsn(ALOAD, 15);
methodVisitor.visitVarInsn(ASTORE, 20);
Label label72 = new Label();
methodVisitor.visitLabel(label72);
methodVisitor.visitLineNumber(293, label72);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", "END", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;");
methodVisitor.visitVarInsn(ASTORE, 21);
methodVisitor.visitJumpInsn(GOTO, label54);
methodVisitor.visitLabel(label37);
methodVisitor.visitLineNumber(297, label37);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalStateException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalStateException", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label54);
methodVisitor.visitLineNumber(300, label54);
methodVisitor.visitFrame(Opcodes.F_FULL, 26, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "java/awt/geom/PathIterator", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "[F", Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/nodes/Marker", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType", Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$1300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 18);
methodVisitor.visitVarInsn(ALOAD, 17);
methodVisitor.visitVarInsn(FLOAD, 22);
methodVisitor.visitVarInsn(FLOAD, 23);
methodVisitor.visitVarInsn(FLOAD, 24);
methodVisitor.visitVarInsn(FLOAD, 25);
methodVisitor.visitVarInsn(FLOAD, 11);
methodVisitor.visitVarInsn(FLOAD, 12);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "paintSingleMarker", "(Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;Lcom/github/weisj/jsvg/rh/nodes/Marker;FFFFFF)V", false);
Label label73 = new Label();
methodVisitor.visitLabel(label73);
methodVisitor.visitLineNumber(302, label73);
methodVisitor.visitVarInsn(ILOAD, 16);
Label label74 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label74);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label74);
methodVisitor.visitLineNumber(304, label74);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 20);
methodVisitor.visitVarInsn(ASTORE, 17);
Label label75 = new Label();
methodVisitor.visitLabel(label75);
methodVisitor.visitLineNumber(305, label75);
methodVisitor.visitVarInsn(ALOAD, 21);
methodVisitor.visitVarInsn(ASTORE, 18);
Label label76 = new Label();
methodVisitor.visitLabel(label76);
methodVisitor.visitLineNumber(306, label76);
methodVisitor.visitJumpInsn(GOTO, label15);
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(307, label16);
methodVisitor.visitFrame(Opcodes.F_FULL, 19, new Object[] {"com/github/weisj/jsvg/rh/renderer/output/Output", "com/github/weisj/jsvg/rh/renderer/RenderContext", "java/awt/geom/PathIterator", "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "[F", Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.FLOAT, Opcodes.TOP, Opcodes.TOP, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/nodes/Marker", Opcodes.INTEGER, "com/github/weisj/jsvg/rh/nodes/Marker", "com/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo", "access$1300", "(Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;)Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 18);
methodVisitor.visitVarInsn(ALOAD, 17);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitVarInsn(FLOAD, 9);
methodVisitor.visitVarInsn(FLOAD, 10);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "paintSingleMarker", "(Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;Lcom/github/weisj/jsvg/rh/nodes/Marker;FFFFFF)V", false);
Label label77 = new Label();
methodVisitor.visitLabel(label77);
methodVisitor.visitLineNumber(309, label77);
methodVisitor.visitInsn(RETURN);
Label label78 = new Label();
methodVisitor.visitLabel(label78);
methodVisitor.visitLocalVariable("dxOut", "F", null, label50, label34, 11);
methodVisitor.visitLocalVariable("dyOut", "F", null, label51, label34, 12);
methodVisitor.visitLocalVariable("dxOut", "F", null, label55, label35, 11);
methodVisitor.visitLocalVariable("dyOut", "F", null, label56, label35, 12);
methodVisitor.visitLocalVariable("dxOut", "F", null, label61, label36, 11);
methodVisitor.visitLocalVariable("dyOut", "F", null, label62, label36, 12);
methodVisitor.visitLocalVariable("dxOut", "F", null, label67, label37, 11);
methodVisitor.visitLocalVariable("dyOut", "F", null, label68, label37, 12);
methodVisitor.visitLocalVariable("type", "I", null, label18, label76, 19);
methodVisitor.visitLocalVariable("nextMarker", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label23, label76, 20);
methodVisitor.visitLocalVariable("nextMarkerType", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;", null, label27, label76, 21);
methodVisitor.visitLocalVariable("xPaint", "F", null, label28, label76, 22);
methodVisitor.visitLocalVariable("yPaint", "F", null, label29, label76, 23);
methodVisitor.visitLocalVariable("dx", "F", null, label30, label76, 24);
methodVisitor.visitLocalVariable("dy", "F", null, label31, label76, 25);
methodVisitor.visitLocalVariable("dxOut", "F", null, label54, label16, 11);
methodVisitor.visitLocalVariable("dyOut", "F", null, label54, label16, 12);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label78, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label78, 1);
methodVisitor.visitLocalVariable("iterator", "Ljava/awt/geom/PathIterator;", null, label0, label78, 2);
methodVisitor.visitLocalVariable("markerInfo", "Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer$ShapeMarkerInfo;", null, label0, label78, 3);
methodVisitor.visitLocalVariable("args", "[F", null, label1, label78, 4);
methodVisitor.visitLocalVariable("x", "F", null, label2, label78, 5);
methodVisitor.visitLocalVariable("y", "F", null, label3, label78, 6);
methodVisitor.visitLocalVariable("xStart", "F", null, label4, label78, 7);
methodVisitor.visitLocalVariable("yStart", "F", null, label5, label78, 8);
methodVisitor.visitLocalVariable("dxIn", "F", null, label6, label78, 9);
methodVisitor.visitLocalVariable("dyIn", "F", null, label7, label78, 10);
methodVisitor.visitLocalVariable("start", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label8, label78, 13);
methodVisitor.visitLocalVariable("mid", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label9, label78, 14);
methodVisitor.visitLocalVariable("end", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label10, label78, 15);
methodVisitor.visitLocalVariable("onlyFirst", "Z", null, label13, label78, 16);
methodVisitor.visitLocalVariable("markerToPaint", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label14, label78, 17);
methodVisitor.visitLocalVariable("markerToPaintType", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;", null, label15, label78, 18);
methodVisitor.visitMaxs(11, 26);
methodVisitor.visitEnd();
}
}
}
private static final class Part5 implements Opcodes {
final ClassWriter classWriter;
Part5(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "paintSingleMarker", "(Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;Lcom/github/weisj/jsvg/rh/nodes/Marker;FFFFFF)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369295360, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369360896, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(11, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(3, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(4, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(314, label0);
methodVisitor.visitVarInsn(ALOAD, 4);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(315, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "$assertionsDisabled", "Z");
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitTypeInsn(NEW, "java/lang/AssertionError");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/AssertionError", "<init>", "()V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(317, label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/Marker", "orientation", "()Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation;", false);
methodVisitor.visitVarInsn(ASTORE, 11);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(318, label3);
methodVisitor.visitVarInsn(ALOAD, 11);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(FLOAD, 7);
methodVisitor.visitVarInsn(FLOAD, 8);
methodVisitor.visitVarInsn(FLOAD, 9);
methodVisitor.visitVarInsn(FLOAD, 10);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/MarkerOrientation", "orientationFor", "(Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;FFFF)F", false);
methodVisitor.visitVarInsn(FSTORE, 12);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(320, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "createChild", "()Lcom/github/weisj/jsvg/rh/renderer/output/Output;", true);
methodVisitor.visitVarInsn(ASTORE, 13);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(321, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor", "instance", "()Lcom/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/impl/context/RenderContextAccessor$Accessor", "deriveForChildGraphics", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", true);
methodVisitor.visitVarInsn(ASTORE, 14);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(323, label6);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(FLOAD, 5);
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(FLOAD, 6);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "translate", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;DD)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(328, label7);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(FLOAD, 12);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/renderer/RenderContext", "rotate", "(Lcom/github/weisj/jsvg/rh/renderer/output/Output;D)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(330, label8);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 14);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/NodeRenderer", "renderNode", "(Lcom/github/weisj/jsvg/rh/nodes/SVGNode;Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/renderer/output/Output;Lcom/github/weisj/jsvg/rh/nodes/prototype/Instantiator;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(332, label9);
methodVisitor.visitVarInsn(ALOAD, 13);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "com/github/weisj/jsvg/rh/renderer/output/Output", "dispose", "()V", true);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(333, label10);
methodVisitor.visitInsn(RETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("shapeNode", "Lcom/github/weisj/jsvg/rh/nodes/ShapeNode;", null, label0, label11, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label11, 1);
methodVisitor.visitLocalVariable("output", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label0, label11, 2);
methodVisitor.visitLocalVariable("type", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation$MarkerType;", null, label0, label11, 3);
methodVisitor.visitLocalVariable("marker", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label11, 4);
methodVisitor.visitLocalVariable("x", "F", null, label0, label11, 5);
methodVisitor.visitLocalVariable("y", "F", null, label0, label11, 6);
methodVisitor.visitLocalVariable("dxIn", "F", null, label0, label11, 7);
methodVisitor.visitLocalVariable("dyIn", "F", null, label0, label11, 8);
methodVisitor.visitLocalVariable("dxOut", "F", null, label0, label11, 9);
methodVisitor.visitLocalVariable("dyOut", "F", null, label0, label11, 10);
methodVisitor.visitLocalVariable("orientation", "Lcom/github/weisj/jsvg/rh/attributes/MarkerOrientation;", null, label3, label11, 11);
methodVisitor.visitLocalVariable("rotation", "F", null, label4, label11, 12);
methodVisitor.visitLocalVariable("markerOutput", "Lcom/github/weisj/jsvg/rh/renderer/output/Output;", null, label5, label11, 13);
methodVisitor.visitLocalVariable("markerContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label6, label11, 14);
methodVisitor.visitMaxs(6, 15);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "paintDebugMarker", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/Graphics2D;Lcom/github/weisj/jsvg/rh/nodes/Marker;F)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369229824, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(4, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(2, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(337, label0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/Marker", "size", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/view/FloatSize;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(339, label1);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Path2D$Float");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Path2D$Float", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(340, label2);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitInsn(DCONST_0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "height", "F");
methodVisitor.visitInsn(FCONST_2);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "moveTo", "(DD)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(341, label3);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "width", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "height", "F");
methodVisitor.visitInsn(FCONST_2);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "lineTo", "(DD)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(342, label4);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitLdcInsn(new Double("0.8"));
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "width", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitLdcInsn(new Float("0.35"));
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "height", "F");
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "moveTo", "(DD)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(343, label5);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "width", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "height", "F");
methodVisitor.visitInsn(FCONST_2);
methodVisitor.visitInsn(FDIV);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "lineTo", "(DD)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(344, label6);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitLdcInsn(new Double("0.8"));
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "width", "F");
methodVisitor.visitInsn(F2D);
methodVisitor.visitInsn(DMUL);
methodVisitor.visitLdcInsn(new Float("0.65"));
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "height", "F");
methodVisitor.visitInsn(FMUL);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Path2D", "lineTo", "(DD)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(346, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "java/awt/BasicStroke");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(new Float("0.5"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/BasicStroke", "<init>", "(F)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "setStroke", "(Ljava/awt/Stroke;)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(348, label8);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "java/awt/Color", "MAGENTA", "Ljava/awt/Color;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Color", "darker", "()Ljava/awt/Color;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Color", "darker", "()Ljava/awt/Color;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "setColor", "(Ljava/awt/Color;)V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(349, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Rectangle2D$Float");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "width", "F");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "height", "F");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Rectangle2D$Float", "<init>", "(FFFF)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "draw", "(Ljava/awt/Shape;)V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(350, label10);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "draw", "(Ljava/awt/Shape;)V", false);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(352, label11);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitInsn(F2D);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "rotate", "(D)V", false);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(354, label12);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(GETSTATIC, "java/awt/Color", "MAGENTA", "Ljava/awt/Color;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "setColor", "(Ljava/awt/Color;)V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(355, label13);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(NEW, "java/awt/geom/Rectangle2D$Float");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitInsn(FCONST_0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "width", "F");
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/FloatSize", "height", "F");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/geom/Rectangle2D$Float", "<init>", "(FFFF)V", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "draw", "(Ljava/awt/Shape;)V", false);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(356, label14);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 5);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/Graphics2D", "draw", "(Ljava/awt/Shape;)V", false);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(357, label15);
methodVisitor.visitInsn(RETURN);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label16, 0);
methodVisitor.visitLocalVariable("g", "Ljava/awt/Graphics2D;", null, label0, label16, 1);
methodVisitor.visitLocalVariable("marker", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label16, 2);
methodVisitor.visitLocalVariable("rotation", "F", null, label0, label16, 3);
methodVisitor.visitLocalVariable("size", "Lcom/github/weisj/jsvg/rh/view/FloatSize;", null, label1, label16, 4);
methodVisitor.visitLocalVariable("p", "Ljava/awt/geom/Path2D;", null, label2, label16, 5);
methodVisitor.visitMaxs(7, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "lambda$paintSingleMarker$0", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Lcom/github/weisj/jsvg/rh/nodes/Marker;FLjava/awt/Graphics2D;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(326, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "paintDebugMarker", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;Ljava/awt/Graphics2D;Lcom/github/weisj/jsvg/rh/nodes/Marker;F)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("markerContext", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("marker", "Lcom/github/weisj/jsvg/rh/nodes/Marker;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("rotation", "F", null, label0, label1, 2);
methodVisitor.visitLocalVariable("g", "Ljava/awt/Graphics2D;", null, label0, label1, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer;"));
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Class", "desiredAssertionStatus", "()Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/renderer/impl/ShapeRenderer", "$assertionsDisabled", "Z");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
