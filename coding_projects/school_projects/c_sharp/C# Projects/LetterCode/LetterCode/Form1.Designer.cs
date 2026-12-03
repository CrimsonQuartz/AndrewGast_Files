namespace LetterCode
{
    partial class Form1
    {
        /// <summary>
        ///  Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        ///  Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        ///  Required method for Designer support - do not modify
        ///  the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            lblMsg = new Label();
            txtMsg = new TextBox();
            btnEncode = new Button();
            SuspendLayout();
            // 
            // lblMsg
            // 
            lblMsg.AutoSize = true;
            lblMsg.Font = new Font("Segoe UI", 9F, FontStyle.Bold, GraphicsUnit.Point);
            lblMsg.Location = new Point(42, 33);
            lblMsg.Name = "lblMsg";
            lblMsg.Size = new Size(357, 20);
            lblMsg.TabIndex = 0;
            lblMsg.Text = "Enter your message to be ENCODED or DECODED:";
            lblMsg.Click += label1_Click;
            // 
            // txtMsg
            // 
            txtMsg.Location = new Point(42, 72);
            txtMsg.Name = "txtMsg";
            txtMsg.Size = new Size(708, 27);
            txtMsg.TabIndex = 1;
            // 
            // btnEncode
            // 
            btnEncode.Font = new Font("Segoe UI", 9F, FontStyle.Bold, GraphicsUnit.Point);
            btnEncode.Location = new Point(182, 142);
            btnEncode.Name = "btnEncode";
            btnEncode.Size = new Size(94, 29);
            btnEncode.TabIndex = 2;
            btnEncode.Text = "Encode";
            btnEncode.UseVisualStyleBackColor = true;
            btnEncode.Click += btnEncode_Click;
            // 
            // Form1
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(773, 397);
            Controls.Add(btnEncode);
            Controls.Add(txtMsg);
            Controls.Add(lblMsg);
            Name = "Form1";
            Text = "LetterCode by Andrew Gast";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private Label lblMsg;
        private TextBox txtMsg;
        private Button btnEncode;
    }
}
